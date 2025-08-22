package com.tome.bootcamp.domain.models.book

import com.tome.bootcamp.domain.models.results.CorrectResult
import com.tome.bootcamp.domain.models.results.IncorrectResult
import com.tome.bootcamp.domain.models.results.Result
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
) {
    fun addTag(tagId: Long): Result<Book> {
        if (tagIds.contains(tagId)) {
            return IncorrectResult("Tag $tagId is already related to this book.")
        }
        return CorrectResult<Book>(copy(tagIds = tagIds + tagId))
    }

    fun removeTag(tagId: Long): Result<Book> {
        if (!tagIds.contains(tagId)) {
            return IncorrectResult("Tag $tagId is not already related to this book.")
        }
        return CorrectResult<Book>(copy(tagIds = tagIds - tagId))
    }

    fun getTagIds(): Set<Long> = tagIds
}
