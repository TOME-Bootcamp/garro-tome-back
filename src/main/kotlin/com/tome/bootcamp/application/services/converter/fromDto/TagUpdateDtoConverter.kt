package com.tome.bootcamp.application.services.converter.fromDto

import com.tome.bootcamp.application.services.dtos.UpdateTagDto
import com.tome.bootcamp.domain.models.tag.Tag
import com.tome.bootcamp.domain.services.UpdateConverter

class TagUpdateDtoConverter : UpdateConverter<UpdateTagDto, Tag> {
    override fun convert(
        dto: UpdateTagDto,
        original: Tag,
    ): Tag =
        Tag(
            id = original.id,
            name = dto.name ?: original.name,
        )
}
