package com.tome.bootcamp.domain.models.repositories

import com.tome.bootcamp.domain.models.author.Author
import com.tome.bootcamp.domain.models.book.Book

interface AuthorRepository : Repository<Author> {
    fun findBooks(): Set<Book>
}
