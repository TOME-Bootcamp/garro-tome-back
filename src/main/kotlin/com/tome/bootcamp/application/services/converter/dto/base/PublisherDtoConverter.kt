package com.tome.bootcamp.application.services.converter.dto.base

import com.tome.bootcamp.application.services.dtos.PublisherDto
import com.tome.bootcamp.domain.model.publisher.Publisher

class PublisherDtoConverter : BaseDtoConverter<PublisherDto, Publisher> {
    override fun convert(dto: PublisherDto): Publisher =
        Publisher(
            id = dto.id,
            name = dto.name,
        )
}
