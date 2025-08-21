package com.tome.bootcamp.infrastructure.jpa

import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.JoinTable
import jakarta.persistence.ManyToMany
import jakarta.persistence.ManyToOne
import java.time.LocalDate

@Entity
data class BookEntity(
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    val id: Long? = null,
    val title: String,
    val isbn: String,
    val releaseDate: LocalDate,
    val pagesAmount: Int,
    val coverUrl: String,
    val synopsis: String,
    @Enumerated(EnumType.STRING)
    val language: Language,
    @ManyToOne
    @JoinColumn(name = "author_id")
    val author: AuthorEntity,
    @ManyToOne
    @JoinColumn(name = "publisher_id")
    val publisher: PublisherEntity,
    @ManyToMany
    @JoinTable(
        name = "book_tags",
        joinColumns = [JoinColumn(name = "book_id")],
        inverseJoinColumns = [JoinColumn(name = "tag_id")],
    )
    val tags: Collection<TagEntity> = emptySet(),
)
