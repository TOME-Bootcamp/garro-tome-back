package com.tome.bootcamp.application.services.converter.fromDto

import com.tome.bootcamp.application.services.converter.MultipleConverter
import com.tome.bootcamp.application.services.dtos.ReadAuthorDto
import com.tome.bootcamp.application.services.dtos.ReadBookDto
import com.tome.bootcamp.application.services.dtos.ReadPublisherDto
import com.tome.bootcamp.application.services.dtos.ReadTagDto
import com.tome.bootcamp.domain.models.author.Author
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.models.publisher.Publisher
import com.tome.bootcamp.domain.models.tag.Tag
import com.tome.bootcamp.domain.services.BaseConverter

class BookReadDtoConverter(
    private val authorConverter: BaseConverter<ReadAuthorDto, Author>,
    private val publisherConverter: BaseConverter<ReadPublisherDto, Publisher>,
    private val tagConverter: BaseConverter<ReadTagDto, Tag>,
    private val multipleTagConverter: MultipleConverter<ReadTagDto, Tag> = MultipleConverter(tagConverter),
) : BaseConverter<ReadBookDto, Book> {
    override fun convert(original: ReadBookDto): Book =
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
