package com.tome.bootcamp.application.services.converter.dto.base

import com.tome.bootcamp.application.services.dtos.CreatePublisherDto
import com.tome.bootcamp.domain.model.publisher.Publisher

class PublisherCreateDtoConverter : BaseDtoConverter<CreatePublisherDto, Publisher> {
    override fun convert(dto: CreatePublisherDto): Publisher =
        Publisher(
            name = dto.name,
        )
}
