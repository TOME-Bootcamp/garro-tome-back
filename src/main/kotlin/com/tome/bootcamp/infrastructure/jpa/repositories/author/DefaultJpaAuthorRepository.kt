package com.tome.bootcamp.infrastructure.jpa.repositories.author

import com.tome.bootcamp.application.services.converter.MultipleConverter
import com.tome.bootcamp.domain.models.author.Author
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.models.repositories.AuthorRepository
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.infrastructure.jpa.entities.AuthorEntity
import com.tome.bootcamp.infrastructure.jpa.entities.BookEntity
import com.tome.bootcamp.infrastructure.jpa.repositories.book.SpringDataBookRepository
import org.springframework.stereotype.Repository
import kotlin.jvm.optionals.getOrNull

@Repository
class DefaultJpaAuthorRepository(
    private val springAuthorRepository: SpringDataAuthorRepository,
    private val springBookRepository: SpringDataBookRepository,
    private val toAuthorDomainConverter: BaseConverter<AuthorEntity, Author>,
    private val multipleToAuthorDomainConverter: MultipleConverter<AuthorEntity, Author> = MultipleConverter(toAuthorDomainConverter),
    private val toBookDomainConverter: BaseConverter<BookEntity, Book>,
    private val multipleToBookDomainConverter: MultipleConverter<BookEntity, Book> = MultipleConverter(toBookDomainConverter),
    private val toAuthorJpaConverter: BaseConverter<Author, AuthorEntity>,
) : AuthorRepository<Long> {
    override fun save(entity: Author): Author {
        val repoAuthor: AuthorEntity = springAuthorRepository.save(toAuthorJpaConverter.convert(entity))
        return toAuthorDomainConverter.convert(repoAuthor)
    }

    override fun findById(id: Long): Author? {
        val repoAuthor: AuthorEntity? = springAuthorRepository.findById(id).getOrNull()
        if (repoAuthor != null) {
            return toAuthorDomainConverter.convert(repoAuthor)
        }
        return null
    }

    override fun findAll(): Collection<Author> {
        val repoAuthors: Collection<AuthorEntity> = springAuthorRepository.findAll()
        return multipleToAuthorDomainConverter.convert(repoAuthors)
    }

    override fun deleteById(id: Long) {
        springAuthorRepository.deleteById(id)
    }

    override fun findAuthorBooks(id: Long): Collection<Book> {
        val repoBooks: Collection<BookEntity> = springBookRepository.findByAuthorId(id)
        return multipleToBookDomainConverter.convert(repoBooks)
    }
}
