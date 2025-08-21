package com.tome.bootcamp.application.services.converter.toModel

import com.tome.bootcamp.application.services.dtos.PublisherDto
import com.tome.bootcamp.domain.models.publisher.Publisher
import com.tome.bootcamp.domain.services.BaseConverter

class PublisherModelConverter : BaseConverter<Publisher, PublisherDto> {
    override fun convert(dto: Publisher): PublisherDto =
        PublisherDto(
            id = requireNotNull(dto.id) { "Publisher id cannot be null" },
            name = dto.name,
        )
}
