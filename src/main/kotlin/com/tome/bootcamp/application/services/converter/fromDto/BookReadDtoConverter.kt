package com.tome.bootcamp.application.services.converter.fromDto

import com.tome.bootcamp.application.services.dtos.ReadBookDto
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.services.BaseConverter

class BookReadDtoConverter : BaseConverter<ReadBookDto, Book> {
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
            authorId = original.authorId,
            publisherId = original.publisherId,
        )
}
