package com.tome.bootcamp.application.services.converter.toDto

import com.tome.bootcamp.application.services.dtos.UpdatePublisherDto
import com.tome.bootcamp.domain.models.publisher.Publisher
import com.tome.bootcamp.domain.services.UpdateConverter

class PublisherUpdateDtoConverter : UpdateConverter<UpdatePublisherDto, Publisher> {
    override fun convert(
        dto: UpdatePublisherDto,
        original: Publisher,
    ): Publisher =
        Publisher(
            name = dto.name ?: original.name,
        )
}
