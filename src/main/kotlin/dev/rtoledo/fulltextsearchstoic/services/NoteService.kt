package dev.rtoledo.fulltextsearchstoic.services

import dev.rtoledo.fulltextsearchstoic.models.Note
import dev.rtoledo.fulltextsearchstoic.repositories.NoteRepository
import dev.rtoledo.fulltextsearchstoic.utils.CsvParser
import dev.rtoledo.fulltextsearchstoic.utils.NoteCsvRow
import jakarta.transaction.Transactional
import org.springframework.data.domain.Pageable
import org.springframework.jdbc.core.BatchPreparedStatementSetter
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.stereotype.Service
import java.io.InputStream
import java.sql.PreparedStatement

@Service
class NoteService(
  private val repo: NoteRepository,
  private val jdbcTemplate: JdbcTemplate
) {
  fun search(q: String, pageable: Pageable): List<Note> {
    return repo.search(q, pageable)
  }

  fun count(): Long = repo.count()

  @Transactional
  fun importCSV(inputStream: InputStream, batchSize: Int = 100) {
    val seq = CsvParser.parse(inputStream)
    val sql = "INSERT INTO notes (quote, author, book, tags) VALUES (?, ?, ?, ?)"

    val rows = seq.iterator()
    var buffer = mutableListOf<NoteCsvRow>()
    var batchNumber = 0

    while (rows.hasNext()) {
      buffer.add(rows.next())

      if (buffer.size >= batchSize) {
        batchNumber++
        batchInsert(buffer, sql, batchNumber)
        buffer.clear()
      }
    }

    if (buffer.isNotEmpty()) {
      batchNumber++
      batchInsert(buffer, sql, batchNumber)
    }
  }

  private fun batchInsert(rows: List<NoteCsvRow>, sql: String, batchNumber: Int) {
    jdbcTemplate.batchUpdate(sql, object : BatchPreparedStatementSetter {
      override fun setValues(ps: PreparedStatement, i: Int) {
        val r = rows[i]

        ps.setString(1, r.quote)
        ps.setString(2, r.author)
        ps.setString(3, r.book)
        ps.setString(4, r.tags)
      }

      override fun getBatchSize(): Int = rows.size
    })

    println("[IMPORT] Batch $batchNumber inserted with ${rows.size} notes")
  }

  fun listAll(): List<Note> = repo.findAll()
}
