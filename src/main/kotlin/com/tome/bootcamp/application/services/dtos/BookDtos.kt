package com.tome.bootcamp.application.services.dtos

import com.tome.bootcamp.infrastructure.jpa.entities.Language
import java.time.LocalDate

// Output DTOs
data class ReadBookDto(
    val id: Long,
    val title: String,
    val isbn: String,
    val releaseDate: LocalDate,
    val pagesAmount: Int,
    val coverUrl: String,
    val synopsis: String,
    val language: Language,
    val author: ReadAuthorDto,
    val publisher: ReadPublisherDto,
    val tags: Collection<ReadTagDto> = emptySet(),
)

// Input DTOs
data class CreateBookDto(
    val title: String,
    val isbn: String,
    val releaseDate: LocalDate,
    val pagesAmount: Int,
    val coverUrl: String,
    val synopsis: String,
    val language: Language,
    val authorId: Long,
    val publisherId: Long,
)

data class UpdateBookDto(
    val title: String? = null,
    val isbn: String? = null,
    val releaseDate: LocalDate? = null,
    val pagesAmount: Int? = null,
    val coverUrl: String? = null,
    val synopsis: String? = null,
    val language: Language? = null,
    val authorId: Long? = null,
    val publisherId: Long? = null,
)
