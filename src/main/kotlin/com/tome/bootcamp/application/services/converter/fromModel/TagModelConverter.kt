package com.tome.bootcamp.application.services.converter.fromModel

import com.tome.bootcamp.application.services.dtos.ReadTagDto
import com.tome.bootcamp.domain.models.tag.Tag
import com.tome.bootcamp.domain.services.BaseConverter

class TagModelConverter : BaseConverter<Tag, ReadTagDto> {
    override fun convert(original: Tag): ReadTagDto =
        ReadTagDto(
            id = requireNotNull(original.id) { "Tag id cannot be null" },
            name = original.name,
        )
}
