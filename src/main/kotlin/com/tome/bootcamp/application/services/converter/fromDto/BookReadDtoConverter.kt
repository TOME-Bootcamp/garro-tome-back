package com.tome.bootcamp.application.services.converter.fromDto

import com.tome.bootcamp.application.services.dtos.ReadBookDto
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.services.BaseConverter

class BookReadDtoConverter : BaseConverter<ReadBookDto, Book> {
    override fun convert(dto: ReadBookDto): Book =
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
