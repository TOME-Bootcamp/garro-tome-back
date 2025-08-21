package com.tome.bootcamp.application.services.converter.toDto

import com.tome.bootcamp.application.services.dtos.CreateTagDto
import com.tome.bootcamp.domain.models.tag.Tag
import com.tome.bootcamp.domain.services.BaseConverter

class TagCreateDtoConverter : BaseConverter<CreateTagDto, Tag> {
    override fun convert(dto: CreateTagDto): Tag =
        Tag(
            name = dto.name,
        )
}
