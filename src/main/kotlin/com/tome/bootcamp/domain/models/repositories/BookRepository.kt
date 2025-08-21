package com.tome.bootcamp.domain.models.repositories

import com.tome.bootcamp.domain.models.author.Author
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.models.publisher.Publisher
import com.tome.bootcamp.domain.models.tag.Tag

interface BookRepository : Repository<Book> {
    fun findAuthor(id: Long): Author?

    fun findPublisher(id: Long): Publisher?

    fun findTags(ids: Collection<Long>): Collection<Tag>
}
