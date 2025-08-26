package com.tome.bootcamp.application.services.converter.fromDto

import com.tome.bootcamp.application.services.dtos.UpdateBookDto
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.models.repositories.AuthorRepository
import com.tome.bootcamp.domain.models.repositories.PublisherRepository
import com.tome.bootcamp.domain.services.UpdateConverter

class BookUpdateDtoConverter(
    private val authorRepository: AuthorRepository<Long>,
    private val publisherRepository: PublisherRepository<Long>,
) : UpdateConverter<UpdateBookDto, Book> {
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
            author = dto.authorId?.let { id -> authorRepository.findById(id) } ?: original.author,
            publisher = dto.publisherId?.let { id -> publisherRepository.findById(id) } ?: original.publisher,
            tags = original.tags,
        )
}
