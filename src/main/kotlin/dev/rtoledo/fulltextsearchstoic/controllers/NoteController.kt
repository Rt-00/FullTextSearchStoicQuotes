package dev.rtoledo.fulltextsearchstoic.controllers

import dev.rtoledo.fulltextsearchstoic.models.Note
import dev.rtoledo.fulltextsearchstoic.services.NoteService
import org.springframework.data.domain.PageRequest
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/notes")
class NoteController(
  private val noteService: NoteService
) {

  @GetMapping("/search")
  fun search(
    @RequestParam q: String,
    @RequestParam(defaultValue = "0") page: Int,
    @RequestParam(defaultValue = "20") size: Int
  ): List<Note> {
    val pageable = PageRequest.of(page, size)
    return noteService.search(q, pageable)
  }

  @GetMapping
  fun listAll(): List<Note> = noteService.listAll()
}