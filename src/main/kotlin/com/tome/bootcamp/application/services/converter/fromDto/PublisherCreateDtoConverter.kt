package com.tome.bootcamp.application.services.converter.fromDto

import com.tome.bootcamp.application.services.dtos.CreatePublisherDto
import com.tome.bootcamp.domain.models.publisher.Publisher
import com.tome.bootcamp.domain.services.BaseConverter

class PublisherCreateDtoConverter : BaseConverter<CreatePublisherDto, Publisher> {
    override fun convert(original: CreatePublisherDto): Publisher =
        Publisher(
            name = original.name,
        )
}
