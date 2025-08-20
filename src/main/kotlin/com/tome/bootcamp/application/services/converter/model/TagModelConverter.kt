package com.tome.bootcamp.application.services.converter.model

import com.tome.bootcamp.application.services.dtos.TagDto
import com.tome.bootcamp.infrastructure.jpa.Tag

class TagModelConverter : ModelConverter<Tag, TagDto> {
    override fun convert(element: Tag): TagDto =
        TagDto(
            id = requireNotNull(element.id) { "Tag id cannot be null" },
            name = element.name,
        )
}
