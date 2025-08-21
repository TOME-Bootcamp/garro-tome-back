package com.tome.bootcamp.application.services.converter.dto.base

import com.tome.bootcamp.application.services.dtos.AuthorDto
import com.tome.bootcamp.domain.model.author.Author

class AuthorDtoConverter : BaseDtoConverter<AuthorDto, Author> {
    override fun convert(dto: AuthorDto): Author =
        Author(
            id = dto.id,
            name = dto.name,
            surname = dto.surname,
        )
}
