package com.tome.bootcamp.infrastructure.jpa.entities

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.ManyToMany
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.LocalDate

@Entity
@Table(name = "book")
data class BookEntity(
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    val id: Long? = null,
    val title: String,
    val isbn: String,
    val releaseDate: LocalDate,
    val pagesAmount: Int,
    val coverUrl: String,
    @Column(columnDefinition = "text")
    val synopsis: String,
    @Enumerated(EnumType.STRING)
    val language: Language,
    @ManyToOne
    val author: AuthorEntity,
    @ManyToOne
    val publisher: PublisherEntity,
    @ManyToMany
    val tags: Collection<TagEntity> = emptySet(),
)
