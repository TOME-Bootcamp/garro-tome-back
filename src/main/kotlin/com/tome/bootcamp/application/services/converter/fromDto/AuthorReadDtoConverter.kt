package com.tome.bootcamp.application.services.converter.fromDto

import com.tome.bootcamp.application.services.dtos.ReadAuthorDto
import com.tome.bootcamp.domain.models.author.Author
import com.tome.bootcamp.domain.services.BaseConverter

class AuthorReadDtoConverter : BaseConverter<ReadAuthorDto, Author> {
    override fun convert(original: ReadAuthorDto): Author =
        Author(
            id = original.id,
            name = original.name,
            surname = original.surname,
        )
}
