package com.tome.bootcamp.infrastructure.jpa.converters.fromJpa

import com.tome.bootcamp.domain.models.publisher.Publisher
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.infrastructure.jpa.entities.PublisherEntity
import org.springframework.stereotype.Service

@Service
class PublisherJpaConverter : BaseConverter<PublisherEntity, Publisher> {
    override fun convert(original: PublisherEntity): Publisher =
        Publisher(
            id = original.id,
            name = original.name,
            bookIds = (original.books.map { requireNotNull(it.id) { "Book id cannot be null." } }).toSet(),
        )
}
