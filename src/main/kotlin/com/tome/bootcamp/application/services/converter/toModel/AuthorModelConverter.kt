package com.tome.bootcamp.application.services.converter.toModel

import com.tome.bootcamp.application.services.dtos.AuthorDto
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.infrastructure.jpa.Author

class AuthorModelConverter : BaseConverter<Author, AuthorDto> {
    override fun convert(dto: Author): AuthorDto =
        AuthorDto(
            id = requireNotNull(dto.id) { "Author id cannot be null" },
            name = dto.name,
            surname = dto.surname,
        )
}
