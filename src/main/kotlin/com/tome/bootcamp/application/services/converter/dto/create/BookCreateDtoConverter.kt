package com.tome.bootcamp.application.services.converter.dto.create

import com.tome.bootcamp.application.services.dtos.CreateBookDto
import com.tome.bootcamp.domain.model.book.Book

class BookCreateDtoConverter : CreateDtoConverter<CreateBookDto, Book> {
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
