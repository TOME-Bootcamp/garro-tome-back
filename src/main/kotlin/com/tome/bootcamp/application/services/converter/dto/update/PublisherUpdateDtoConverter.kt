package com.tome.bootcamp.application.services.converter.dto.update

import com.tome.bootcamp.application.services.dtos.UpdatePublisherDto
import com.tome.bootcamp.domain.model.publisher.Publisher

class PublisherUpdateDtoConverter : UpdateDtoConverter<UpdatePublisherDto, Publisher> {
    override fun convert(
        dto: UpdatePublisherDto,
        original: Publisher,
    ): Publisher =
        Publisher(
            name = dto.name ?: original.name,
        )
}
