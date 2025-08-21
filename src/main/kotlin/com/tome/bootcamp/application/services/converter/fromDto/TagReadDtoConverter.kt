package com.tome.bootcamp.application.services.converter.fromDto

import com.tome.bootcamp.application.services.dtos.ReadTagDto
import com.tome.bootcamp.domain.models.tag.Tag
import com.tome.bootcamp.domain.services.BaseConverter

class TagReadDtoConverter : BaseConverter<ReadTagDto, Tag> {
    override fun convert(dto: ReadTagDto): Tag =
        Tag(
            id = dto.id,
            name = dto.name,
        )
}
