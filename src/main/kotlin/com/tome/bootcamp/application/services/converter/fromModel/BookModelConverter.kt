package com.tome.bootcamp.application.services.converter.fromModel

import com.tome.bootcamp.application.services.dtos.ReadBookDto
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.services.BaseConverter

class BookModelConverter : BaseConverter<Book, ReadBookDto> {
    override fun convert(dto: Book): ReadBookDto =
        ReadBookDto(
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
