package com.tome.bootcamp.infrastructure.jpa.config.converters.publisher

import com.tome.bootcamp.application.services.converter.fromDto.PublisherCreateDtoConverter
import com.tome.bootcamp.application.services.converter.fromDto.PublisherReadDtoConverter
import com.tome.bootcamp.application.services.converter.fromDto.PublisherUpdateDtoConverter
import com.tome.bootcamp.application.services.converter.fromModel.PublisherModelConverter
import com.tome.bootcamp.application.services.dtos.CreatePublisherDto
import com.tome.bootcamp.application.services.dtos.ReadPublisherDto
import com.tome.bootcamp.application.services.dtos.UpdatePublisherDto
import com.tome.bootcamp.domain.models.publisher.Publisher
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.domain.services.UpdateConverter
import com.tome.bootcamp.infrastructure.jpa.config.converters.ConverterConfig
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class PublisherConverterConfig : ConverterConfig<CreatePublisherDto, ReadPublisherDto, UpdatePublisherDto, Publisher> {
    @Bean("createDtoToPublisherConverter")
    override fun createDtoConverter(): BaseConverter<CreatePublisherDto, Publisher> = PublisherCreateDtoConverter()

    @Bean("readDtoToPublisherConverter")
    override fun readDtoConverter(): BaseConverter<ReadPublisherDto, Publisher> = PublisherReadDtoConverter()

    @Bean("updateDtoToPublisherConverter")
    override fun updateDtoConverter(): UpdateConverter<UpdatePublisherDto, Publisher> = PublisherUpdateDtoConverter()

    @Bean("publisherToReadDtoConverter")
    override fun modelConverter(): BaseConverter<Publisher, ReadPublisherDto> = PublisherModelConverter()
}
