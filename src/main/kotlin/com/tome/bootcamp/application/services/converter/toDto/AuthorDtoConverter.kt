package com.tome.bootcamp.application.services.converter.toDto

import com.tome.bootcamp.application.services.dtos.AuthorDto
import com.tome.bootcamp.domain.models.author.Author
import com.tome.bootcamp.domain.services.BaseConverter

class AuthorDtoConverter : BaseConverter<AuthorDto, Author> {
    override fun convert(dto: AuthorDto): Author =
        Author(
            id = dto.id,
            name = dto.name,
            surname = dto.surname,
        )
}
