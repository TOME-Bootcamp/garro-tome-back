package com.tome.bootcamp.infrastructure.jpa.config.services.book

import com.tome.bootcamp.application.services.create.CreateService
import com.tome.bootcamp.application.services.create.DefaultCreateService
import com.tome.bootcamp.application.services.delete.DefaultDeleteService
import com.tome.bootcamp.application.services.delete.DeleteService
import com.tome.bootcamp.application.services.dtos.CreateBookDto
import com.tome.bootcamp.application.services.dtos.ReadBookDto
import com.tome.bootcamp.application.services.dtos.UpdateBookDto
import com.tome.bootcamp.application.services.read.DefaultReadService
import com.tome.bootcamp.application.services.read.ReadService
import com.tome.bootcamp.application.services.update.DefaultUpdateService
import com.tome.bootcamp.application.services.update.UpdateService
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.models.repositories.BookRepository
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.domain.services.UpdateConverter
import com.tome.bootcamp.infrastructure.jpa.config.services.ServiceConfig
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class BookServiceConfig(
    private val repository: BookRepository<Long>,
    private val createDtoConverter: BaseConverter<CreateBookDto, Book>,
    private val updateDtoConverter: UpdateConverter<UpdateBookDto, Book>,
    private val readDtoConverter: BaseConverter<ReadBookDto, Book>,
    private val modelConverter: BaseConverter<Book, ReadBookDto>,
) : ServiceConfig<Long, CreateBookDto, ReadBookDto, UpdateBookDto> {
    @Bean("createBookService")
    override fun createService(): CreateService<CreateBookDto, ReadBookDto> =
        DefaultCreateService(repository, createDtoConverter, modelConverter)

    @Bean("readBookService")
    override fun readService(): ReadService<Long, ReadBookDto> = DefaultReadService(repository, modelConverter)

    @Bean("updateBookService")
    override fun updateService(): UpdateService<Long, UpdateBookDto, ReadBookDto> =
        DefaultUpdateService(repository, readDtoConverter, updateDtoConverter, modelConverter, readService())

    @Bean("deleteBookService")
    override fun deleteService(): DeleteService<Long> = DefaultDeleteService<Long, Book>(repository)
}
