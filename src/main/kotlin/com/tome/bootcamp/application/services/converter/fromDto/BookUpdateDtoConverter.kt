package com.tome.bootcamp.application.services.converter.fromDto

import com.tome.bootcamp.application.services.dtos.UpdateBookDto
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.services.UpdateConverter

class BookUpdateDtoConverter : UpdateConverter<UpdateBookDto, Book> {
    override fun convert(
        dto: UpdateBookDto,
        original: Book,
    ): Book =
        Book(
            id = original.id,
            title = dto.title ?: original.title,
            isbn = dto.isbn ?: original.isbn,
            releaseDate = dto.releaseDate ?: original.releaseDate,
            pagesAmount = dto.pagesAmount ?: original.pagesAmount,
            coverUrl = dto.coverUrl ?: original.coverUrl,
            synopsis = dto.synopsis ?: original.synopsis,
            language = dto.language ?: original.language,
            authorId = dto.authorId ?: original.authorId,
            publisherId = dto.publisherId ?: original.publisherId,
            tagIds = original.tagIds,
        )
}
