package com.tome.bootcamp.infrastructure.jpa.converters.fromJpa

import com.tome.bootcamp.domain.models.tag.Tag
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.infrastructure.jpa.entities.TagEntity
import org.springframework.stereotype.Service

@Service
class TagJpaConverter : BaseConverter<TagEntity, Tag> {
    override fun convert(original: TagEntity): Tag =
        Tag(
            id = original.id,
            name = original.name,
            bookIds = (original.books.map { requireNotNull(it.id) { "Book id cannot be null." } }).toSet(),
        )
}
