package com.tome.bootcamp.application.services.read.book

import com.tome.bootcamp.application.services.converter.MultipleConverter
import com.tome.bootcamp.application.services.dtos.ReadBookDto
import com.tome.bootcamp.application.services.read.DefaultReadService
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.models.repositories.BookRepository
import com.tome.bootcamp.domain.services.BaseConverter

class BookReadService(
    private val repository: BookRepository<Long>,
    private val modelConverter: BaseConverter<Book, ReadBookDto>,
    private val multipleModelConverter: MultipleConverter<Book, ReadBookDto> = MultipleConverter(modelConverter),
) : DefaultReadService<Long, ReadBookDto, Book>(repository, modelConverter, multipleModelConverter) {
    fun searchByTitleIsbnAuthor(query: String): Collection<ReadBookDto> =
        multipleModelConverter.convert(repository.findByAuthorOrIsbnOrTitle(query))
}
