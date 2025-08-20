package com.tome.bootcamp.domain.model.repositories

import com.tome.bootcamp.domain.model.author.Author
import com.tome.bootcamp.domain.model.book.Book

interface AuthorRepository : Repository<Author> {
    fun findBooks(): Set<Book>
}
