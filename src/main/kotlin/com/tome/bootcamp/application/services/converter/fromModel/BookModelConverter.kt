package com.tome.bootcamp.application.services.converter.fromModel

import com.tome.bootcamp.application.services.dtos.ReadBookDto
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.services.BaseConverter

class BookModelConverter : BaseConverter<Book, ReadBookDto> {
    override fun convert(original: Book): ReadBookDto =
        ReadBookDto(
            id = requireNotNull(original.id) { "Object id most not be null" },
            isbn = original.isbn,
            title = original.title,
            releaseDate = original.releaseDate,
            pagesAmount = original.pagesAmount,
            coverUrl = original.coverUrl,
            synopsis = original.synopsis,
            language = original.language,
            publisherId = original.publisherId,
            authorId = original.authorId,
            tagIds = original.tagIds,
        )
}
