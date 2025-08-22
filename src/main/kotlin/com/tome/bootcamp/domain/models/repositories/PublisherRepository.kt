package com.tome.bootcamp.domain.models.repositories

import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.models.publisher.Publisher

interface PublisherRepository<IdType> : Repository<IdType, Publisher> {
    fun findBooks(id: IdType): Collection<Book>
}
