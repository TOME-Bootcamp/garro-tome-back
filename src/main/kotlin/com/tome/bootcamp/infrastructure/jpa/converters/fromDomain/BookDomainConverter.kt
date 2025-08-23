package com.tome.bootcamp.infrastructure.jpa.converters.fromDomain

import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.infrastructure.jpa.entities.BookEntity
import com.tome.bootcamp.infrastructure.jpa.repositories.author.SpringDataAuthorRepository
import com.tome.bootcamp.infrastructure.jpa.repositories.publisher.SpringDataPublisherRepository
import org.springframework.stereotype.Service
import kotlin.jvm.optionals.getOrNull

@Service
class BookDomainConverter(
    private val authorRepo: SpringDataAuthorRepository,
    private val publisherRepo: SpringDataPublisherRepository,
) : BaseConverter<Book, BookEntity> {
    override fun convert(original: Book): BookEntity =
        BookEntity(
            id = original.id,
            title = original.title,
            isbn = original.isbn,
            releaseDate = original.releaseDate,
            pagesAmount = original.pagesAmount,
            coverUrl = original.coverUrl,
            synopsis = original.synopsis,
            language = original.language,
            author = requireNotNull(authorRepo.findById(original.authorId).getOrNull()) { "Author does not exist." },
            publisher = requireNotNull(publisherRepo.findById(original.publisherId).getOrNull()) { "Publisher does not exist." },
        )
}
