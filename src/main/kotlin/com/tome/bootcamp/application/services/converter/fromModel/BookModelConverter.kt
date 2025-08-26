package com.tome.bootcamp.application.services.converter.fromModel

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

class BookModelConverter(
    private val publisherConverter: BaseConverter<Publisher, ReadPublisherDto>,
    private val authorConverter: BaseConverter<Author, ReadAuthorDto>,
    private val tagConverter: BaseConverter<Tag, ReadTagDto>,
    private val multipleTagConverter: MultipleConverter<Tag, ReadTagDto> = MultipleConverter(tagConverter),
) : BaseConverter<Book, ReadBookDto> {
    override fun convert(original: Book): ReadBookDto =
        ReadBookDto(
            id = requireNotNull(original.id) { "Object id most not be null" },
            isbn = original.isbn,
            title = original.title,
            releaseDate = original.releaseDate,
            pagesAmount = original.pagesAmount,
            coverUrl = original.coverUrl,
            synopsis = original.synopsis,
            language = original.language,
            publisher = publisherConverter.convert(original.publisher),
            author = authorConverter.convert(original.author),
            tags = multipleTagConverter.convert(original.tags),
        )
}
