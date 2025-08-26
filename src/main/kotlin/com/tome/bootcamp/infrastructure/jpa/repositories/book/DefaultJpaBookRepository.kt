package com.tome.bootcamp.infrastructure.jpa.repositories.book

import com.tome.bootcamp.application.services.converter.MultipleConverter
import com.tome.bootcamp.domain.models.author.Author
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.models.publisher.Publisher
import com.tome.bootcamp.domain.models.repositories.BookRepository
import com.tome.bootcamp.domain.models.tag.Tag
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.infrastructure.jpa.entities.AuthorEntity
import com.tome.bootcamp.infrastructure.jpa.entities.BookEntity
import com.tome.bootcamp.infrastructure.jpa.entities.PublisherEntity
import com.tome.bootcamp.infrastructure.jpa.entities.TagEntity
import com.tome.bootcamp.infrastructure.jpa.repositories.author.SpringDataAuthorRepository
import com.tome.bootcamp.infrastructure.jpa.repositories.publisher.SpringDataPublisherRepository
import com.tome.bootcamp.infrastructure.jpa.repositories.tag.SpringDataTagRepository
import org.springframework.stereotype.Repository
import kotlin.jvm.optionals.getOrNull

@Repository
class DefaultJpaBookRepository(
    private val bookRepository: SpringDataBookRepository,
    private val authorRepository: SpringDataAuthorRepository,
    private val tagRepository: SpringDataTagRepository,
    private val publisherRepository: SpringDataPublisherRepository,
    private val toBookDomainConverter: BaseConverter<BookEntity, Book>,
    private val toTagDomainConverter: BaseConverter<TagEntity, Tag>,
    private val toPublisherDomainConverter: BaseConverter<PublisherEntity, Publisher>,
    private val toAuthorDomainConverter: BaseConverter<AuthorEntity, Author>,
    private val toMultipleBookDomainConverter: MultipleConverter<BookEntity, Book> = MultipleConverter(toBookDomainConverter),
    private val toMultipleTagDomainConverter: MultipleConverter<TagEntity, Tag> = MultipleConverter(toTagDomainConverter),
    private val toBookJpaConverter: BaseConverter<Book, BookEntity>,
) : BookRepository<Long> {
    override fun save(entity: Book): Book {
        val repoBook: BookEntity = bookRepository.save(toBookJpaConverter.convert(entity))
        return toBookDomainConverter.convert(repoBook)
    }

    override fun findById(id: Long): Book? {
        val repoBook: BookEntity? = bookRepository.findById(id).getOrNull()
        if (repoBook != null) {
            return toBookDomainConverter.convert(repoBook)
        }
        return null
    }

    override fun findAll(): Collection<Book> {
        val repoBooks: Collection<BookEntity> = bookRepository.findAll()
        return toMultipleBookDomainConverter.convert(repoBooks)
    }

    override fun deleteById(id: Long) {
        bookRepository.deleteById(id)
    }

    override fun findAuthor(id: Long): Author? {
        val repoAuthor: AuthorEntity? = authorRepository.findById(id).getOrNull()
        if (repoAuthor != null) {
            return toAuthorDomainConverter.convert(repoAuthor)
        }
        return null
    }

    override fun findPublisher(id: Long): Publisher? {
        val repoPublisher: PublisherEntity? = publisherRepository.findById(id).getOrNull()
        if (repoPublisher != null) {
            return toPublisherDomainConverter.convert(repoPublisher)
        }
        return null
    }

    override fun findTags(ids: Collection<Long>): Collection<Tag> {
        val repoTags: Collection<TagEntity> = tagRepository.findAllById(ids)
        return toMultipleTagDomainConverter.convert(repoTags)
    }

    override fun findByAuthorOrIsbnOrTitle(query: String): Collection<Book> {
        var entityResults: Set<BookEntity> =
            bookRepository.findByTitleContainingIgnoreCase(query).toSet()
        entityResults = entityResults + bookRepository.findByIsbnContainingIgnoreCase(query)
        entityResults = entityResults +
            bookRepository.findByAuthorNameContainingIgnoreCase(query)
        entityResults = entityResults + bookRepository.findByAuthorSurnameContainingIgnoreCase(query)
        return toMultipleBookDomainConverter.convert(entityResults)
    }
}
