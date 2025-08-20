package com.tome.bootcamp.domain.model.publisher

import com.tome.bootcamp.domain.model.results.CorrectResult
import com.tome.bootcamp.domain.model.results.IncorrectResult
import com.tome.bootcamp.domain.model.results.Result

data class Publisher(
    val id: Long? = null,
    val name: String,
    val bookIds: Set<Long> = emptySet(),
) {
    fun addBook(bookId: Long): Result {
        if (bookIds.contains(bookId)) {
            return IncorrectResult("Book $bookId is already related to this publisher.")
        }
        return CorrectResult<Publisher>(copy(bookIds = bookIds + bookId))
    }

    fun removeTag(bookId: Long): Result {
        if (!bookIds.contains(bookId)) {
            return IncorrectResult("Book $bookId is not already related to this publisher.")
        }
        return CorrectResult<Publisher>(copy(bookIds = bookIds - bookId))
    }

    fun getBookIds(): Set<Long> = bookIds
}
