package com.tome.bootcamp.application.services.converter.fromDto

import com.tome.bootcamp.application.services.dtos.CreateBookDto
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.services.BaseConverter

class BookCreateDtoConverter : BaseConverter<CreateBookDto, Book> {
    override fun convert(dto: CreateBookDto): Book =
        Book(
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
