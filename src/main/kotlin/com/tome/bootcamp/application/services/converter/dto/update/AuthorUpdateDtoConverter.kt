package com.tome.bootcamp.application.services.converter.dto.update

import com.tome.bootcamp.application.services.dtos.UpdateAuthorDto
import com.tome.bootcamp.domain.model.author.Author

class AuthorUpdateDtoConverter : UpdateDtoConverter<UpdateAuthorDto, Author> {
    override fun convert(
        dto: UpdateAuthorDto,
        original: Author,
    ): Author =
        Author(
            name = dto.name ?: original.name,
            surname = dto.surname ?: original.surname,
        )
}
