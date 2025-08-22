package com.tome.bootcamp.domain.models.book

import com.tome.bootcamp.infrastructure.jpa.entities.Language
import java.time.LocalDate

data class Book(
    val id: Long? = null,
    val title: String,
    val isbn: String,
    val releaseDate: LocalDate,
    val pagesAmount: Int,
    val coverUrl: String,
    val synopsis: String,
    val language: Language,
    val authorId: Long,
    val publisherId: Long,
    val tagIds: Set<Long> = emptySet(),
)
