package com.tome.bootcamp.domain.model.repositories

import com.tome.bootcamp.domain.model.book.Book
import com.tome.bootcamp.domain.model.publisher.Publisher

interface PublisherRepository : Repository<Publisher> {
    fun findBooks(): Set<Book>
}
