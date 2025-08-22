package com.tome.bootcamp.infrastructure.jpa.config.repositories.publisher

import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.models.publisher.Publisher
import com.tome.bootcamp.domain.models.repositories.PublisherRepository
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.infrastructure.jpa.config.repositories.RepositoriesConfig
import com.tome.bootcamp.infrastructure.jpa.entities.BookEntity
import com.tome.bootcamp.infrastructure.jpa.entities.PublisherEntity
import com.tome.bootcamp.infrastructure.jpa.repositories.book.SpringDataBookRepository
import com.tome.bootcamp.infrastructure.jpa.repositories.publisher.DefaultJpaPublisherRepository
import com.tome.bootcamp.infrastructure.jpa.repositories.publisher.SpringDataPublisherRepository
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class PublisherRepositoryConfig(
    private val springPublisherRepo: SpringDataPublisherRepository,
    private val springBookRepo: SpringDataBookRepository,
    private val toPublisherDomainConverter: BaseConverter<PublisherEntity, Publisher>,
    private val toBookDomainConverter: BaseConverter<BookEntity, Book>,
    private val toPublisherJpaConverter: BaseConverter<Publisher, PublisherEntity>,
) : RepositoriesConfig<Publisher> {
    @Bean
    override fun create(): PublisherRepository =
        DefaultJpaPublisherRepository(
            springPublisherRepository = springPublisherRepo,
            springBookRepository = springBookRepo,
            toPublisherDomainConverter = toPublisherDomainConverter,
            toBookDomainConverter = toBookDomainConverter,
            toPublisherJpaConverter = toPublisherJpaConverter,
        )
}
