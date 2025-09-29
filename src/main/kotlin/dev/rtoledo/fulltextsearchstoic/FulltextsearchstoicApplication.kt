package dev.rtoledo.fulltextsearchstoic

import dev.rtoledo.fulltextsearchstoic.services.NoteService
import org.springframework.boot.CommandLineRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Bean
import org.springframework.core.io.ClassPathResource

@SpringBootApplication
class FulltextsearchstoicApplication {

  @Bean
  fun init(noteService: NoteService): CommandLineRunner = CommandLineRunner {
    val count = noteService.count()

    if (count == 0L) {
      val resource = ClassPathResource("static/stoic_quotes_full.csv")

      if (resource.exists()) {
        println("[INIT] Importing initial CSV file of stoic quotes: ${resource.path}")
        noteService.importCSV(resource.inputStream)
      } else {
        println("[INIT] resources/static/stoic_quotes_full.csv not found.")
      }
    } else {
      println("[INIT] DB already have $count registers of stoic quotes")
    }
  }

}

fun main(args: Array<String>) {
  runApplication<FulltextsearchstoicApplication>(*args)
}
