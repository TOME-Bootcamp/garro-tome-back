package com.tome.bootcamp.application.services.converter.fromModel

import com.tome.bootcamp.application.services.dtos.ReadAuthorDto
import com.tome.bootcamp.domain.models.author.Author
import com.tome.bootcamp.domain.services.BaseConverter

class AuthorModelConverter : BaseConverter<Author, ReadAuthorDto> {
    override fun convert(dto: Author): ReadAuthorDto =
        ReadAuthorDto(
            id = requireNotNull(dto.id) { "Author id cannot be null" },
            name = dto.name,
            surname = dto.surname,
        )
}
