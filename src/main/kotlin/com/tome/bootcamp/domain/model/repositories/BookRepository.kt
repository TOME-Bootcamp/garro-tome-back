package com.tome.bootcamp.domain.model.repositories

import com.tome.bootcamp.domain.model.author.Author
import com.tome.bootcamp.domain.model.book.Book
import com.tome.bootcamp.domain.model.publisher.Publisher
import com.tome.bootcamp.domain.model.tag.Tag

interface BookRepository : Repository<Book> {
    fun findAuthor(): Author

    fun findPublisher(): Publisher

    fun findTags(): Set<Tag>
}
