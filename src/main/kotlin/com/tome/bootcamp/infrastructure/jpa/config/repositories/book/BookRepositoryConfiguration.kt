package com.tome.bootcamp.infrastructure.jpa.config.repositories.book

import com.tome.bootcamp.domain.models.author.Author
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.models.publisher.Publisher
import com.tome.bootcamp.domain.models.repositories.Repository
import com.tome.bootcamp.domain.models.tag.Tag
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.infrastructure.jpa.config.repositories.RepositoriesConfig
import com.tome.bootcamp.infrastructure.jpa.entities.AuthorEntity
import com.tome.bootcamp.infrastructure.jpa.entities.BookEntity
import com.tome.bootcamp.infrastructure.jpa.entities.PublisherEntity
import com.tome.bootcamp.infrastructure.jpa.entities.TagEntity
import com.tome.bootcamp.infrastructure.jpa.repositories.author.SpringDataAuthorRepository
import com.tome.bootcamp.infrastructure.jpa.repositories.book.DefaultJpaBookRepository
import com.tome.bootcamp.infrastructure.jpa.repositories.book.SpringDataBookRepository
import com.tome.bootcamp.infrastructure.jpa.repositories.publisher.SpringDataPublisherRepository
import com.tome.bootcamp.infrastructure.jpa.repositories.tag.SpringDataTagRepository
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class BookRepositoryConfiguration(
    private val bookRepository: SpringDataBookRepository,
    private val authorRepository: SpringDataAuthorRepository,
    private val tagRepository: SpringDataTagRepository,
    private val publisherRepository: SpringDataPublisherRepository,
    private val toBookDomainConverter: BaseConverter<BookEntity, Book>,
    private val toTagDomainConverter: BaseConverter<TagEntity, Tag>,
    private val toPublisherDomainConverter: BaseConverter<PublisherEntity, Publisher>,
    private val toAuthorDomainConverter: BaseConverter<AuthorEntity, Author>,
    private val toBookJpaConverter: BaseConverter<Book, BookEntity>,
) : RepositoriesConfig<Book> {
    @Bean
    override fun create(): Repository<Book> {
        DefaultJpaBookRepository(
            bookRepository = bookRepository,
            authorRepository = authorRepository,
            tagRepository = tagRepository,
            publisherRepository = publisherRepository,
            toBookDomainConverter = toBookDomainConverter,
            toTagDomainConverter = toTagDomainConverter,
            toPublisherDomainConverter = toPublisherDomainConverter,
            toAuthorDomainConverter = toAuthorDomainConverter,
            toBookJpaConverter = toBookJpaConverter,
        )
    }
}
