package com.tome.bootcamp.application.services.converter.dto.create

import com.tome.bootcamp.application.services.dtos.CreateAuthorDto
import com.tome.bootcamp.domain.model.author.Author

class AuthorCreateDtoConverter : CreateDtoConverter<CreateAuthorDto, Author> {
    override fun convert(dto: CreateAuthorDto): Author =
        Author(
            name = dto.name,
            surname = dto.surname,
        )
}
