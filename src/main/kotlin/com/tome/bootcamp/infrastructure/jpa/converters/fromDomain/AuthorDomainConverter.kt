package com.tome.bootcamp.infrastructure.jpa.converters.fromDomain

import com.tome.bootcamp.domain.models.author.Author
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.infrastructure.jpa.entities.AuthorEntity
import org.springframework.stereotype.Service

@Service
class AuthorDomainConverter : BaseConverter<Author, AuthorEntity> {
    override fun convert(original: Author): AuthorEntity =
        AuthorEntity(
            id = original.id,
            name = original.name,
            surname = original.surname,
        )
}
