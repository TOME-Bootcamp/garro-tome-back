package com.tome.bootcamp.application.services.converter.fromDto

import com.tome.bootcamp.application.services.dtos.ReadAuthorDto
import com.tome.bootcamp.domain.models.author.Author
import com.tome.bootcamp.domain.services.BaseConverter

class AuthorReadDtoConverter : BaseConverter<ReadAuthorDto, Author> {
    override fun convert(dto: ReadAuthorDto): Author =
        Author(
            id = dto.id,
            name = dto.name,
            surname = dto.surname,
        )
}
