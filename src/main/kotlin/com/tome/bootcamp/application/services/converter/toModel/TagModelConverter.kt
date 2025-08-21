package com.tome.bootcamp.application.services.converter.toModel

import com.tome.bootcamp.application.services.dtos.TagDto
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.infrastructure.jpa.Tag

class TagModelConverter : BaseConverter<Tag, TagDto> {
    override fun convert(dto: Tag): TagDto =
        TagDto(
            id = requireNotNull(dto.id) { "Tag id cannot be null" },
            name = dto.name,
        )
}
