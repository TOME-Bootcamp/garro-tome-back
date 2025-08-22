package com.tome.bootcamp.infrastructure.jpa.config.services.tag

import com.tome.bootcamp.application.services.create.CreateService
import com.tome.bootcamp.application.services.create.DefaultCreateService
import com.tome.bootcamp.application.services.delete.DefaultDeleteService
import com.tome.bootcamp.application.services.delete.DeleteService
import com.tome.bootcamp.application.services.dtos.CreateTagDto
import com.tome.bootcamp.application.services.dtos.ReadTagDto
import com.tome.bootcamp.application.services.dtos.UpdateTagDto
import com.tome.bootcamp.application.services.read.DefaultReadService
import com.tome.bootcamp.application.services.read.ReadService
import com.tome.bootcamp.application.services.update.DefaultUpdateService
import com.tome.bootcamp.application.services.update.UpdateService
import com.tome.bootcamp.domain.models.repositories.TagRepository
import com.tome.bootcamp.domain.models.tag.Tag
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.domain.services.UpdateConverter
import com.tome.bootcamp.infrastructure.jpa.config.services.ServiceConfig
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class TagServiceConfig(
    private val repository: TagRepository<Long>,
    private val createDtoConverter: BaseConverter<CreateTagDto, Tag>,
    private val updateDtoConverter: UpdateConverter<UpdateTagDto, Tag>,
    private val readDtoConverter: BaseConverter<ReadTagDto, Tag>,
    private val modelConverter: BaseConverter<Tag, ReadTagDto>,
) : ServiceConfig<Long, CreateTagDto, ReadTagDto, UpdateTagDto> {
    @Bean("createTagService")
    override fun createService(): CreateService<CreateTagDto, ReadTagDto> =
        DefaultCreateService(repository, createDtoConverter, modelConverter)

    @Bean("readTagService")
    override fun readService(): ReadService<Long, ReadTagDto> = DefaultReadService(repository, modelConverter)

    @Bean("updateTagService")
    override fun updateService(): UpdateService<Long, UpdateTagDto, ReadTagDto> =
        DefaultUpdateService(repository, readDtoConverter, updateDtoConverter, modelConverter, readService())

    @Bean("deleteTagService")
    override fun deleteService(): DeleteService<Long> = DefaultDeleteService<Long, Tag>(repository)
}
