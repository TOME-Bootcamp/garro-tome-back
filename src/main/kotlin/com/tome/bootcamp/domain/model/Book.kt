package com.tome.bootcamp.domain.model

import com.tome.bootcamp.infrastructure.jpa.Author
import com.tome.bootcamp.infrastructure.jpa.Language
import com.tome.bootcamp.infrastructure.jpa.Publisher
import com.tome.bootcamp.infrastructure.jpa.Tag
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
    val author: Author,
    val publisher: Publisher,
    var tags: Set<Tag> = emptySet(),
)
