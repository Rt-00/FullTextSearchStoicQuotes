package dev.rtoledo.fulltextsearchstoic.models

import jakarta.persistence.*

@Entity
@Table(name = "notes")
data class Note(
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  val id: Long = 0,

  @Column(columnDefinition = "text")
  var quote: String? = null,


  @Column(columnDefinition = "text")
  var author: String? = null,


  @Column(columnDefinition = "text")
  var book: String? = null,


  @Column(columnDefinition = "text")
  var tags: String? = null,


// map the tsvector column (read-only) — Hibernate doesn't have a native tsvector type, so store as String
  @Column(name = "tsv", columnDefinition = "tsvector", insertable = false, updatable = false)
  var tsv: String? = null
)
