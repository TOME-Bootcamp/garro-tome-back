package com.tome.bootcamp.infrastructure.jpa.converters.fromJpa

import com.tome.bootcamp.application.services.converter.MultipleConverter
import com.tome.bootcamp.domain.models.author.Author
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.models.publisher.Publisher
import com.tome.bootcamp.domain.models.tag.Tag
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.infrastructure.jpa.entities.AuthorEntity
import com.tome.bootcamp.infrastructure.jpa.entities.BookEntity
import com.tome.bootcamp.infrastructure.jpa.entities.PublisherEntity
import com.tome.bootcamp.infrastructure.jpa.entities.TagEntity
import org.springframework.stereotype.Service

@Service
class BookJpaConverter(
    private val authorConverter: BaseConverter<AuthorEntity, Author>,
    private val publisherConverter: BaseConverter<PublisherEntity, Publisher>,
    private val tagConverter: BaseConverter<TagEntity, Tag>,
    private val multipleTagConverter: MultipleConverter<TagEntity, Tag> = MultipleConverter(tagConverter),
) : BaseConverter<BookEntity, Book> {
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
            author = authorConverter.convert(original.author),
            publisher = publisherConverter.convert(original.publisher),
            tags = multipleTagConverter.convert(original.tags),
        )
}
