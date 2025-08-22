package com.tome.bootcamp.infrastructure.jpa.converters.fromJpa

import com.tome.bootcamp.domain.models.author.Author
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.infrastructure.jpa.entities.AuthorEntity
import org.springframework.stereotype.Service

@Service
class AuthorJpaConverter : BaseConverter<AuthorEntity, Author> {
    override fun convert(original: AuthorEntity): Author =
        Author(
            id = original.id,
            name = original.name,
            surname = original.surname,
            bookIds = (original.books.map { requireNotNull(it.id) { "Book id cannot be null." } }).toSet(),
        )
}
