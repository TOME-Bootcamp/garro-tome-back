package com.tome.bootcamp.application.services.converter.fromDto

import com.tome.bootcamp.application.services.dtos.CreateBookDto
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.services.BaseConverter

class BookCreateDtoConverter : BaseConverter<CreateBookDto, Book> {
    override fun convert(original: CreateBookDto): Book =
        Book(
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
