package com.tome.bootcamp.infrastructure.jpa.config.converters.book

import com.tome.bootcamp.application.services.converter.fromDto.BookCreateDtoConverter
import com.tome.bootcamp.application.services.converter.fromDto.BookReadDtoConverter
import com.tome.bootcamp.application.services.converter.fromDto.BookUpdateDtoConverter
import com.tome.bootcamp.application.services.converter.fromModel.BookModelConverter
import com.tome.bootcamp.application.services.dtos.CreateBookDto
import com.tome.bootcamp.application.services.dtos.ReadBookDto
import com.tome.bootcamp.application.services.dtos.UpdateBookDto
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.domain.services.UpdateConverter
import com.tome.bootcamp.infrastructure.jpa.config.converters.ConverterConfig
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class BookConverterConfig : ConverterConfig<CreateBookDto, ReadBookDto, UpdateBookDto, Book> {
    @Bean("createDtoToBookConverter")
    override fun createDtoConverter(): BaseConverter<CreateBookDto, Book> = BookCreateDtoConverter()

    @Bean("readDtoToBookConverter")
    override fun readDtoConverter(): BaseConverter<ReadBookDto, Book> = BookReadDtoConverter()

    @Bean("updateDtoToBookConverter")
    override fun updateDtoConverter(): UpdateConverter<UpdateBookDto, Book> = BookUpdateDtoConverter()

    @Bean("authorToReadDtoConverter")
    override fun modelConverter(): BaseConverter<Book, ReadBookDto> = BookModelConverter()
}
