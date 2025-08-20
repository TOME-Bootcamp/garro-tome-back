package com.tome.bootcamp.application.services.converter.model

import com.tome.bootcamp.application.services.dtos.AuthorDto
import com.tome.bootcamp.infrastructure.jpa.Author

class AuthorModelConverter : ModelConverter<Author, AuthorDto> {
    override fun convert(element: Author): AuthorDto =
        AuthorDto(
            id = requireNotNull(element.id) { "Author id cannot be null" },
            name = element.name,
            surname = element.surname,
        )
}
