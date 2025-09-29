package dev.rtoledo.fulltextsearchstoic.repositories

import dev.rtoledo.fulltextsearchstoic.models.Note
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param

interface NoteRepository : JpaRepository<Note, Long> {

  @Query(
    value = """
      SELECT
        *
      FROM
        notes
      WHERE
        tsv @@ plainto_tsquery('english', :q)
      ORDER BY
        ts_rank(tsv, plainto_tsquery('english', :q)) DESC
    """,
    nativeQuery = true
  )
  fun search(@Param("q") q: String, pageable: Pageable): List<Note>
}