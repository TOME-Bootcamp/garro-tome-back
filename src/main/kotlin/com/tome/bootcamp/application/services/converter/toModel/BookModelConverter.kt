package com.tome.bootcamp.application.services.converter.toModel

import com.tome.bootcamp.application.services.dtos.BookDto
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.services.BaseConverter

class BookModelConverter : BaseConverter<Book, BookDto> {
    override fun convert(dto: Book): BookDto =
        BookDto(
            id = requireNotNull(dto.id) { "Object id most not be null" },
            isbn = dto.isbn,
            title = dto.title,
            releaseDate = dto.releaseDate,
            pagesAmount = dto.pagesAmount,
            coverUrl = dto.coverUrl,
            synopsis = dto.synopsis,
            language = dto.language,
            publisherId = dto.publisherId,
            authorId = dto.authorId,
            tagIds = dto.tagIds,
        )
}
