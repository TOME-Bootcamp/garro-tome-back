package com.tome.bootcamp.application.services.converter.dto.update

import com.tome.bootcamp.application.services.dtos.UpdateTagDto
import com.tome.bootcamp.domain.model.tag.Tag

class TagUpdateDtoConverter : UpdateDtoConverter<UpdateTagDto, Tag> {
    override fun convert(
        dto: UpdateTagDto,
        original: Tag,
    ): Tag =
        Tag(
            name = dto.name ?: original.name,
        )
}
