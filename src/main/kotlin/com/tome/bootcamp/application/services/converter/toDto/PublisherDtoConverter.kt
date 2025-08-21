package com.tome.bootcamp.application.services.converter.toDto

import com.tome.bootcamp.application.services.dtos.PublisherDto
import com.tome.bootcamp.domain.models.publisher.Publisher
import com.tome.bootcamp.domain.services.BaseConverter

class PublisherDtoConverter : BaseConverter<PublisherDto, Publisher> {
    override fun convert(dto: PublisherDto): Publisher =
        Publisher(
            id = dto.id,
            name = dto.name,
        )
}
