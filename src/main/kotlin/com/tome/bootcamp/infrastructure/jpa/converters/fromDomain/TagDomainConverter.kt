package com.tome.bootcamp.infrastructure.jpa.converters.fromDomain

import com.tome.bootcamp.domain.models.tag.Tag
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.infrastructure.jpa.entities.TagEntity
import org.springframework.stereotype.Service

@Service
class TagDomainConverter : BaseConverter<Tag, TagEntity> {
    override fun convert(original: Tag): TagEntity =
        TagEntity(
            id = original.id,
            name = original.name,
        )
}
