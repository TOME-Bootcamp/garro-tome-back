package com.tome.bootcamp.application.services.converter.dto.create

import com.tome.bootcamp.application.services.dtos.CreateTagDto
import com.tome.bootcamp.domain.model.tag.Tag

class TagCreateDtoConverter : CreateDtoConverter<CreateTagDto, Tag> {
    override fun convert(dto: CreateTagDto): Tag =
        Tag(
            name = dto.name,
        )
}
