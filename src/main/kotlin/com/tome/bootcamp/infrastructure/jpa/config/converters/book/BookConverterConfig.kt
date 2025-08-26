package com.tome.bootcamp.infrastructure.jpa.config.converters.book

import com.tome.bootcamp.application.services.converter.fromDto.BookCreateDtoConverter
import com.tome.bootcamp.application.services.converter.fromDto.BookReadDtoConverter
import com.tome.bootcamp.application.services.converter.fromDto.BookUpdateDtoConverter
import com.tome.bootcamp.application.services.converter.fromModel.BookModelConverter
import com.tome.bootcamp.application.services.dtos.CreateBookDto
import com.tome.bootcamp.application.services.dtos.ReadAuthorDto
import com.tome.bootcamp.application.services.dtos.ReadBookDto
import com.tome.bootcamp.application.services.dtos.ReadPublisherDto
import com.tome.bootcamp.application.services.dtos.ReadTagDto
import com.tome.bootcamp.application.services.dtos.UpdateBookDto
import com.tome.bootcamp.domain.models.author.Author
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.models.publisher.Publisher
import com.tome.bootcamp.domain.models.repositories.AuthorRepository
import com.tome.bootcamp.domain.models.repositories.PublisherRepository
import com.tome.bootcamp.domain.models.tag.Tag
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.domain.services.UpdateConverter
import com.tome.bootcamp.infrastructure.jpa.config.converters.ConverterConfig
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class BookConverterConfig(
    private val publisherConverter: BaseConverter<Publisher, ReadPublisherDto>,
    private val authorToDtoConverter: BaseConverter<Author, ReadAuthorDto>,
    private val authorFromDtoConverter: BaseConverter<ReadAuthorDto, Author>,
    private val tagToDtoConverter: BaseConverter<Tag, ReadTagDto>,
    private val tagFromDtoConverter: BaseConverter<ReadTagDto, Tag>,
    private val publisherFromDtoConverter: BaseConverter<ReadPublisherDto, Publisher>,
    private val authorRepository: AuthorRepository<Long>,
    private val publisherRepository: PublisherRepository<Long>,
) : ConverterConfig<CreateBookDto, ReadBookDto, UpdateBookDto, Book> {
    @Bean("createDtoToBookConverter")
    override fun createDtoConverter(): BaseConverter<CreateBookDto, Book> = BookCreateDtoConverter(authorRepository, publisherRepository)

    @Bean("readDtoToBookConverter")
    override fun readDtoConverter(): BaseConverter<ReadBookDto, Book> =
        BookReadDtoConverter(authorFromDtoConverter, publisherFromDtoConverter, tagFromDtoConverter)

    @Bean("updateDtoToBookConverter")
    override fun updateDtoConverter(): UpdateConverter<UpdateBookDto, Book> = BookUpdateDtoConverter(authorRepository, publisherRepository)

    @Bean("bookToReadDtoConverter")
    override fun modelConverter(): BaseConverter<Book, ReadBookDto> =
        BookModelConverter(publisherConverter, authorToDtoConverter, tagToDtoConverter)
}
