package com.tome.bootcamp.application.services.converter.fromModel

import com.tome.bootcamp.application.services.dtos.ReadPublisherDto
import com.tome.bootcamp.domain.models.publisher.Publisher
import com.tome.bootcamp.domain.services.BaseConverter

class PublisherModelConverter : BaseConverter<Publisher, ReadPublisherDto> {
    override fun convert(original: Publisher): ReadPublisherDto =
        ReadPublisherDto(
            id = requireNotNull(original.id) { "Publisher id cannot be null" },
            name = original.name,
        )
}
