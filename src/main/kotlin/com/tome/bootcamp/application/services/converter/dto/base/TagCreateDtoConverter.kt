package com.tome.bootcamp.application.services.converter.dto.base

import com.tome.bootcamp.application.services.dtos.CreateTagDto
import com.tome.bootcamp.domain.model.tag.Tag

class TagCreateDtoConverter : BaseDtoConverter<CreateTagDto, Tag> {
    override fun convert(dto: CreateTagDto): Tag =
        Tag(
            name = dto.name,
        )
}
