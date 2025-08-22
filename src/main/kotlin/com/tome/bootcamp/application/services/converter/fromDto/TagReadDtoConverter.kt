package com.tome.bootcamp.application.services.converter.fromDto

import com.tome.bootcamp.application.services.dtos.ReadTagDto
import com.tome.bootcamp.domain.models.tag.Tag
import com.tome.bootcamp.domain.services.BaseConverter

class TagReadDtoConverter : BaseConverter<ReadTagDto, Tag> {
    override fun convert(original: ReadTagDto): Tag =
        Tag(
            id = original.id,
            name = original.name,
        )
}
