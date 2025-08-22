package com.tome.bootcamp.domain.models.repositories

import com.tome.bootcamp.domain.models.author.Author
import com.tome.bootcamp.domain.models.book.Book

interface AuthorRepository<IdType> : Repository<IdType, Author> {
    fun findAuthorBooks(id: IdType): Collection<Book>
}
