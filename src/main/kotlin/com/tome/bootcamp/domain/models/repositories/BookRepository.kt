package com.tome.bootcamp.domain.models.repositories

import com.tome.bootcamp.domain.models.author.Author
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.models.publisher.Publisher
import com.tome.bootcamp.domain.models.tag.Tag

interface BookRepository<IdType> : Repository<IdType, Book> {
    fun findAuthor(id: IdType): Author?

    fun findPublisher(id: IdType): Publisher?

    fun findTags(ids: Collection<IdType>): Collection<Tag>

    fun findByAuthorOrIsbnOrTitle(query: String): Collection<Book>
}
