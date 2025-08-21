package com.tome.bootcamp.application.services.converter.toDto

import com.tome.bootcamp.application.services.dtos.BookDto
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.services.BaseConverter

class BookDtoConverter : BaseConverter<BookDto, Book> {
    override fun convert(dto: BookDto): Book =
        Book(
            id = dto.id,
            title = dto.title,
            isbn = dto.isbn,
            releaseDate = dto.releaseDate,
            pagesAmount = dto.pagesAmount,
            coverUrl = dto.coverUrl,
            synopsis = dto.synopsis,
            language = dto.language,
            authorId = dto.authorId,
            publisherId = dto.publisherId,
        )
}
