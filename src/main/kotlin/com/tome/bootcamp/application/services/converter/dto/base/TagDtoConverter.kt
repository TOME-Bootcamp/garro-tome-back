package com.tome.bootcamp.application.services.converter.dto.base

import com.tome.bootcamp.application.services.dtos.TagDto
import com.tome.bootcamp.domain.model.tag.Tag

class TagDtoConverter : BaseDtoConverter<TagDto, Tag> {
    override fun convert(dto: TagDto): Tag =
        Tag(
            id = dto.id,
            name = dto.name,
        )
}
