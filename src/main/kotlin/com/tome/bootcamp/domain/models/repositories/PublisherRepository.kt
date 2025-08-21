package com.tome.bootcamp.domain.models.repositories

import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.models.publisher.Publisher

interface PublisherRepository : Repository<Publisher> {
    fun findBooks(id: Long): Collection<Book>
}
