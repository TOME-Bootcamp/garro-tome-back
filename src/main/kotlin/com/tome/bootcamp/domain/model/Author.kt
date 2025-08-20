package com.tome.bootcamp.domain.model

data class Author(
    val id: Long? = null,
    val name: String,
    val surname: String,
    private val bookIds: Set<Long> = emptySet(),
) {
    fun addBook(bookId: Long): Author = copy(bookIds = bookIds + bookId)

    fun removeBook(bookId: Long): Author = copy(bookIds = bookIds - bookId)

    fun getBooks(): Set<Long> = bookIds
}
