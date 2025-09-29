package dev.rtoledo.fulltextsearchstoic.dtos

import dev.rtoledo.fulltextsearchstoic.models.Note

data class NoteDto(
  val id: Long?,
  val quote: String?,
  val author: String?,
  val book: String?,
  val tags: String?
) {
  companion object {
    fun from(entity: Note) = NoteDto(
      entity.id,
      entity.quote,
      entity.author,
      entity.book,
      entity.tags
    )
  }
}
