package com.tome.bootcamp.domain.model.author

import com.tome.bootcamp.domain.model.results.CorrectResult
import com.tome.bootcamp.domain.model.results.IncorrectResult
import com.tome.bootcamp.domain.model.results.Result

data class Author(
    val id: Long? = null,
    val name: String,
    val surname: String,
    private val bookIds: Set<Long> = emptySet(),
) {
    fun addBook(bookId: Long): Result {
        if (bookIds.contains(bookId)) {
            return IncorrectResult("Book $bookId is already related to this author.")
        }
        return CorrectResult<Author>(copy(bookIds = bookIds + bookId))
    }

    fun removeBook(bookId: Long): Result {
        if (!bookIds.contains(bookId)) {
            return IncorrectResult("Book $bookId is not related to this author.")
        }
        return CorrectResult<Author>(copy(bookIds = bookIds - bookId))
    }

    fun getBooks(): Set<Long> = bookIds
}
