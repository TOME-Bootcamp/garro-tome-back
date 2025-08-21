package com.tome.bootcamp.application.services.converter.toDto

import com.tome.bootcamp.application.services.dtos.TagDto
import com.tome.bootcamp.domain.models.tag.Tag
import com.tome.bootcamp.domain.services.BaseConverter

class TagDtoConverter : BaseConverter<TagDto, Tag> {
    override fun convert(dto: TagDto): Tag =
        Tag(
            id = dto.id,
            name = dto.name,
        )
}
