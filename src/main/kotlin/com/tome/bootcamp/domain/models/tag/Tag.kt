package com.tome.bootcamp.domain.models.tag

import com.tome.bootcamp.domain.models.results.CorrectResult
import com.tome.bootcamp.domain.models.results.IncorrectResult
import com.tome.bootcamp.domain.models.results.Result

data class Tag(
    val id: Long? = null,
    val name: String,
    val bookIds: Set<Long> = emptySet(),
) {
    fun addBook(bookId: Long): Result<Tag> {
        if (bookIds.contains(bookId)) {
            return IncorrectResult("Book $bookId is already related to this tag.")
        }
        return CorrectResult<Tag>(copy(bookIds = bookIds + bookId))
    }

    fun removeTag(bookId: Long): Result<Tag> {
        if (!bookIds.contains(bookId)) {
            return IncorrectResult("Book $bookId is not already related to this tag.")
        }
        return CorrectResult<Tag>(copy(bookIds = bookIds - bookId))
    }

    fun getBookIds(): Set<Long> = bookIds
}
