package com.tome.bootcamp.infrastructure.jpa.converters.fromJpa

import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.infrastructure.jpa.entities.BookEntity
import org.springframework.stereotype.Service

@Service
class BookJpaConverter : BaseConverter<BookEntity, Book> {
    override fun convert(original: BookEntity): Book =
        Book(
            id = original.id,
            title = original.title,
            isbn = original.isbn,
            releaseDate = original.releaseDate,
            pagesAmount = original.pagesAmount,
            coverUrl = original.coverUrl,
            synopsis = original.synopsis,
            language = original.language,
            authorId = requireNotNull(original.author.id) { "Author entity id can not be null" },
            publisherId = requireNotNull(original.publisher.id) { "Publisher id can not be null" },
        )
}
