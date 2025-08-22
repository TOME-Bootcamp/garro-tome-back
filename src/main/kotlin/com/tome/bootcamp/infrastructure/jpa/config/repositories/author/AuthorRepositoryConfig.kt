package com.tome.bootcamp.infrastructure.jpa.config.repositories.author

import com.tome.bootcamp.domain.models.author.Author
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.models.repositories.AuthorRepository
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.infrastructure.jpa.config.repositories.RepositoriesConfig
import com.tome.bootcamp.infrastructure.jpa.entities.AuthorEntity
import com.tome.bootcamp.infrastructure.jpa.entities.BookEntity
import com.tome.bootcamp.infrastructure.jpa.repositories.author.DefaultJpaAuthorRepository
import com.tome.bootcamp.infrastructure.jpa.repositories.author.SpringDataAuthorRepository
import com.tome.bootcamp.infrastructure.jpa.repositories.book.SpringDataBookRepository
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class AuthorRepositoryConfig(
    private val springAuthorRepo: SpringDataAuthorRepository,
    private val springBookRepo: SpringDataBookRepository,
    private val toAuthorDomainConverter: BaseConverter<AuthorEntity, Author>,
    private val toBookDomainConverter: BaseConverter<BookEntity, Book>,
    private val toAuthorJpaConverter: BaseConverter<Author, AuthorEntity>,
) : RepositoriesConfig<Author> {
    @Bean
    override fun create(): AuthorRepository =
        DefaultJpaAuthorRepository(
            springAuthorRepository = springAuthorRepo,
            springBookRepository = springBookRepo,
            toAuthorDomainConverter = toAuthorDomainConverter,
            toBookDomainConverter = toBookDomainConverter,
            toAuthorJpaConverter = toAuthorJpaConverter,
        )
}
