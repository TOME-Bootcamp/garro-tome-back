package com.tome.bootcamp.infrastructure.jpa.converters.fromDomain

import com.tome.bootcamp.domain.models.publisher.Publisher
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.infrastructure.jpa.entities.PublisherEntity
import org.springframework.stereotype.Service

@Service
class PublisherDomainConverter : BaseConverter<Publisher, PublisherEntity> {
    override fun convert(original: Publisher): PublisherEntity =
        PublisherEntity(
            id = original.id,
            name = original.name,
        )
}
