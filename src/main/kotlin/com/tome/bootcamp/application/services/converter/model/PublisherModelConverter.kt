package com.tome.bootcamp.application.services.converter.model

import com.tome.bootcamp.application.services.dtos.PublisherDto
import com.tome.bootcamp.domain.model.publisher.Publisher

class PublisherModelConverter : ModelConverter<Publisher, PublisherDto> {
    override fun convert(element: Publisher): PublisherDto =
        PublisherDto(
            id = requireNotNull(element.id) { "Publisher id cannot be null" },
            name = element.name,
        )
}
