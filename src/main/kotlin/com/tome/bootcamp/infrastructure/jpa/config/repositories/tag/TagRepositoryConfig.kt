package com.tome.bootcamp.infrastructure.jpa.config.repositories.tag

import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.models.repositories.TagRepository
import com.tome.bootcamp.domain.models.tag.Tag
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.infrastructure.jpa.config.repositories.RepositoriesConfig
import com.tome.bootcamp.infrastructure.jpa.entities.BookEntity
import com.tome.bootcamp.infrastructure.jpa.entities.TagEntity
import com.tome.bootcamp.infrastructure.jpa.repositories.book.SpringDataBookRepository
import com.tome.bootcamp.infrastructure.jpa.repositories.tag.DefaultJpaTagRepository
import com.tome.bootcamp.infrastructure.jpa.repositories.tag.SpringDataTagRepository
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class TagRepositoryConfig(
    private val springTagRepo: SpringDataTagRepository,
    private val springBookRepo: SpringDataBookRepository,
    private val toTagDomainConverter: BaseConverter<TagEntity, Tag>,
    private val toBookDomainConverter: BaseConverter<BookEntity, Book>,
    private val toTagJpaConverter: BaseConverter<Tag, TagEntity>,
) : RepositoriesConfig<Tag> {
    @Bean
    override fun create(): TagRepository =
        DefaultJpaTagRepository(
            springTagRepository = springTagRepo,
            springBookRepository = springBookRepo,
            toTagDomainConverter = toTagDomainConverter,
            toBookDomainConverter = toBookDomainConverter,
            toTagJpaConverter = toTagJpaConverter,
        )
}
