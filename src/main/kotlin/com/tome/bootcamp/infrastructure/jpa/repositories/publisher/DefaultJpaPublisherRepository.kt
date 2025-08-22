package com.tome.bootcamp.infrastructure.jpa.repositories.publisher

import com.tome.bootcamp.application.services.converter.MultipleConverter
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.models.publisher.Publisher
import com.tome.bootcamp.domain.models.repositories.PublisherRepository
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.infrastructure.jpa.entities.BookEntity
import com.tome.bootcamp.infrastructure.jpa.entities.PublisherEntity
import com.tome.bootcamp.infrastructure.jpa.repositories.book.SpringDataBookRepository
import org.springframework.stereotype.Repository
import kotlin.jvm.optionals.getOrNull

@Repository
class DefaultJpaPublisherRepository(
    private val springPublisherRepository: SpringDataPublisherRepository,
    private val springBookRepository: SpringDataBookRepository,
    private val toPublisherDomainConverter: BaseConverter<PublisherEntity, Publisher>,
    private val multipleToPublisherDomainConverter: MultipleConverter<PublisherEntity, Publisher> =
        MultipleConverter(toPublisherDomainConverter),
    private val toBookDomainConverter: BaseConverter<BookEntity, Book>,
    private val multipleToBookDomainConverter: MultipleConverter<BookEntity, Book> = MultipleConverter(toBookDomainConverter),
    private val toPublisherJpaConverter: BaseConverter<Publisher, PublisherEntity>,
) : PublisherRepository<Long> {
    override fun save(entity: Publisher): Publisher {
        val repoPublisher: PublisherEntity = springPublisherRepository.save(toPublisherJpaConverter.convert(entity))
        return toPublisherDomainConverter.convert(repoPublisher)
    }

    override fun findById(id: Long): Publisher? {
        val repoPublisher: PublisherEntity? = springPublisherRepository.findById(id).getOrNull()
        if (repoPublisher != null) {
            return toPublisherDomainConverter.convert(repoPublisher)
        }
        return null
    }

    override fun findAll(): Collection<Publisher> {
        val repoPublishers: Collection<PublisherEntity> = springPublisherRepository.findAll()
        return multipleToPublisherDomainConverter.convert(repoPublishers)
    }

    override fun deleteById(id: Long) {
        springPublisherRepository.deleteById(id)
    }

    override fun findBooks(id: Long): Collection<Book> {
        val repoBooks: Collection<BookEntity> = springBookRepository.findByPublisherId(id)
        return multipleToBookDomainConverter.convert(repoBooks)
    }
}
