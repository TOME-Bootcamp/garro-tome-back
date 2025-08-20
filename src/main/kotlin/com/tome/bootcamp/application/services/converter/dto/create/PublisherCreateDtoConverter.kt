package com.tome.bootcamp.application.services.converter.dto.create

import com.tome.bootcamp.application.services.dtos.CreatePublisherDto
import com.tome.bootcamp.domain.model.publisher.Publisher

class PublisherCreateDtoConverter : CreateDtoConverter<CreatePublisherDto, Publisher> {
    override fun convert(dto: CreatePublisherDto): Publisher =
        Publisher(
            name = dto.name,
        )
}
