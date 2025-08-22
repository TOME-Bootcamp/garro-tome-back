package com.tome.bootcamp.application.services.converter.fromDto

import com.tome.bootcamp.application.services.dtos.ReadPublisherDto
import com.tome.bootcamp.domain.models.publisher.Publisher
import com.tome.bootcamp.domain.services.BaseConverter

class PublisherReadDtoConverter : BaseConverter<ReadPublisherDto, Publisher> {
    override fun convert(original: ReadPublisherDto): Publisher =
        Publisher(
            id = original.id,
            name = original.name,
        )
}
