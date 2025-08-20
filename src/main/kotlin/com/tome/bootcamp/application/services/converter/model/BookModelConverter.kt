package com.tome.bootcamp.application.services.converter.model

import com.tome.bootcamp.application.services.dtos.BookDto
import com.tome.bootcamp.domain.model.book.Book

class BookModelConverter : ModelConverter<Book, BookDto> {
    override fun convert(element: Book): BookDto =
        BookDto(
            id = requireNotNull(element.id) { "Object id most not be null" },
            isbn = element.isbn,
            title = element.title,
            releaseDate = element.releaseDate,
            pagesAmount = element.pagesAmount,
            coverUrl = element.coverUrl,
            synopsis = element.synopsis,
            language = element.language,
            publisherId = element.publisherId,
            authorId = element.authorId,
            tagIds = element.tagIds,
        )
}
