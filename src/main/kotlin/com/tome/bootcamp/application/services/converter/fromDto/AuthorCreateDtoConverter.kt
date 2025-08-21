package com.tome.bootcamp.application.services.converter.fromDto

import com.tome.bootcamp.application.services.dtos.CreateAuthorDto
import com.tome.bootcamp.domain.models.author.Author
import com.tome.bootcamp.domain.services.BaseConverter

class AuthorCreateDtoConverter : BaseConverter<CreateAuthorDto, Author> {
    override fun convert(dto: CreateAuthorDto): Author =
        Author(
            name = dto.name,
            surname = dto.surname,
        )
}
