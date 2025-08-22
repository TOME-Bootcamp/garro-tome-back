package com.tome.bootcamp.infrastructure.jpa.config.services.author

import com.tome.bootcamp.application.services.create.CreateService
import com.tome.bootcamp.application.services.create.DefaultCreateService
import com.tome.bootcamp.application.services.delete.DefaultDeleteService
import com.tome.bootcamp.application.services.delete.DeleteService
import com.tome.bootcamp.application.services.dtos.CreateAuthorDto
import com.tome.bootcamp.application.services.dtos.ReadAuthorDto
import com.tome.bootcamp.application.services.dtos.UpdateAuthorDto
import com.tome.bootcamp.application.services.read.DefaultReadService
import com.tome.bootcamp.application.services.read.ReadService
import com.tome.bootcamp.application.services.update.DefaultUpdateService
import com.tome.bootcamp.application.services.update.UpdateService
import com.tome.bootcamp.domain.models.author.Author
import com.tome.bootcamp.domain.models.repositories.AuthorRepository
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.domain.services.UpdateConverter
import com.tome.bootcamp.infrastructure.jpa.config.services.ServiceConfig
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class AuthorServiceConfig(
    private val repository: AuthorRepository<Long>,
    private val createDtoConverter: BaseConverter<CreateAuthorDto, Author>,
    private val updateDtoConverter: UpdateConverter<UpdateAuthorDto, Author>,
    private val readDtoConverter: BaseConverter<ReadAuthorDto, Author>,
    private val modelConverter: BaseConverter<Author, ReadAuthorDto>,
) : ServiceConfig<Long, CreateAuthorDto, ReadAuthorDto, UpdateAuthorDto> {
    @Bean("createAuthorService")
    override fun createService(): CreateService<CreateAuthorDto, ReadAuthorDto> =
        DefaultCreateService(repository, createDtoConverter, modelConverter)

    @Bean("readAuthorService")
    override fun readService(): ReadService<Long, ReadAuthorDto> = DefaultReadService(repository, modelConverter)

    @Bean("updateAuthorService")
    override fun updateService(): UpdateService<Long, UpdateAuthorDto, ReadAuthorDto> =
        DefaultUpdateService(repository, readDtoConverter, updateDtoConverter, modelConverter, readService())

    @Bean("deleteAuthorService")
    override fun deleteService(): DeleteService<Long> = DefaultDeleteService<Long, Author>(repository)
}
