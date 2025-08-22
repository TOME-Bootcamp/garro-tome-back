package com.tome.bootcamp.infrastructure.jpa.config.services.publisher

import com.tome.bootcamp.application.services.create.CreateService
import com.tome.bootcamp.application.services.create.DefaultCreateService
import com.tome.bootcamp.application.services.delete.DefaultDeleteService
import com.tome.bootcamp.application.services.delete.DeleteService
import com.tome.bootcamp.application.services.dtos.CreatePublisherDto
import com.tome.bootcamp.application.services.dtos.ReadPublisherDto
import com.tome.bootcamp.application.services.dtos.UpdatePublisherDto
import com.tome.bootcamp.application.services.read.DefaultReadService
import com.tome.bootcamp.application.services.read.ReadService
import com.tome.bootcamp.application.services.update.DefaultUpdateService
import com.tome.bootcamp.application.services.update.UpdateService
import com.tome.bootcamp.domain.models.publisher.Publisher
import com.tome.bootcamp.domain.models.repositories.PublisherRepository
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.domain.services.UpdateConverter
import com.tome.bootcamp.infrastructure.jpa.config.services.ServiceConfig
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class PublisherServiceConfig(
    private val repository: PublisherRepository<Long>,
    private val createDtoConverter: BaseConverter<CreatePublisherDto, Publisher>,
    private val updateDtoConverter: UpdateConverter<UpdatePublisherDto, Publisher>,
    private val readDtoConverter: BaseConverter<ReadPublisherDto, Publisher>,
    private val modelConverter: BaseConverter<Publisher, ReadPublisherDto>,
) : ServiceConfig<Long, CreatePublisherDto, ReadPublisherDto, UpdatePublisherDto> {
    @Bean("createPublisherService")
    override fun createService(): CreateService<CreatePublisherDto, ReadPublisherDto> =
        DefaultCreateService(repository, createDtoConverter, modelConverter)

    @Bean("readPublisherService")
    override fun readService(): ReadService<Long, ReadPublisherDto> = DefaultReadService(repository, modelConverter)

    @Bean("updatePublisherService")
    override fun updateService(): UpdateService<Long, UpdatePublisherDto, ReadPublisherDto> =
        DefaultUpdateService(repository, readDtoConverter, updateDtoConverter, modelConverter, readService())

    @Bean("deletePublisherService")
    override fun deleteService(): DeleteService<Long> = DefaultDeleteService<Long, Publisher>(repository)
}
