package dev.rtoledo.fulltextsearchstoic.utils

import org.apache.commons.csv.CSVFormat
import org.apache.commons.csv.CSVParser
import java.io.InputStream

data class NoteCsvRow(
  val quote: String,
  val author: String?,
  val book: String?,
  val tags: String?
)

object CsvParser {
  fun parse(input: InputStream): Sequence<NoteCsvRow> {
    val csvFormater = CSVFormat.DEFAULT.builder()
      .setHeader("Quote", "Author", "Book", "Tags")
      .setSkipHeaderRecord(true)
      .setTrim(true)
      .get()

    val csvParser = CSVParser.parse(
      input,
      Charsets.UTF_8,
      csvFormater
    )

    return csvParser.records.asSequence().map { rec ->
      NoteCsvRow(
        quote = rec.get("Quote"),
        author = rec.get("Author").takeIf { it.isNotBlank() },
        book = rec.get("Book").takeIf { it.isNotBlank() },
        tags = rec.get("Tags").takeIf { it.isNotBlank() }
      )
    }
  }
}