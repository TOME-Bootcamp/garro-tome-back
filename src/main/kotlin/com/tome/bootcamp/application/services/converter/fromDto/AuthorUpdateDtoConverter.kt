package com.tome.bootcamp.application.services.converter.fromDto

import com.tome.bootcamp.application.services.dtos.UpdateAuthorDto
import com.tome.bootcamp.domain.models.author.Author
import com.tome.bootcamp.domain.services.UpdateConverter

class AuthorUpdateDtoConverter : UpdateConverter<UpdateAuthorDto, Author> {
    override fun convert(
        dto: UpdateAuthorDto,
        original: Author,
    ): Author =
        Author(
            id = original.id,
            name = dto.name ?: original.name,
            surname = dto.surname ?: original.surname,
        )
}
