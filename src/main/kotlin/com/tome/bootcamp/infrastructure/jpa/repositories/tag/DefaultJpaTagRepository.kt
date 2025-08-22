package com.tome.bootcamp.infrastructure.jpa.repositories.tag

import com.tome.bootcamp.application.services.converter.MultipleConverter
import com.tome.bootcamp.domain.models.book.Book
import com.tome.bootcamp.domain.models.repositories.TagRepository
import com.tome.bootcamp.domain.models.tag.Tag
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.infrastructure.jpa.entities.BookEntity
import com.tome.bootcamp.infrastructure.jpa.entities.TagEntity
import com.tome.bootcamp.infrastructure.jpa.repositories.book.SpringDataBookRepository
import org.springframework.stereotype.Repository
import kotlin.jvm.optionals.getOrNull

@Repository
class DefaultJpaTagRepository(
    private val springTagRepository: SpringDataTagRepository,
    private val springBookRepository: SpringDataBookRepository,
    private val toTagDomainConverter: BaseConverter<TagEntity, Tag>,
    private val multipleToTagDomainConverter: MultipleConverter<TagEntity, Tag> = MultipleConverter(toTagDomainConverter),
    private val toBookDomainConverter: BaseConverter<BookEntity, Book>,
    private val multipleToBookDomainConverter: MultipleConverter<BookEntity, Book> = MultipleConverter(toBookDomainConverter),
    private val toTagJpaConverter: BaseConverter<Tag, TagEntity>,
    private val toMultipleTagJpaConverter: MultipleConverter<Tag, TagEntity> = MultipleConverter(toTagJpaConverter),
) : TagRepository<Long> {
    override fun save(entity: Tag): Tag {
        val repoTag: TagEntity = springTagRepository.save(toTagJpaConverter.convert(entity))
        return toTagDomainConverter.convert(repoTag)
    }

    override fun findById(id: Long): Tag? {
        val repoTag: TagEntity? = springTagRepository.findById(id).getOrNull()
        if (repoTag != null) {
            return toTagDomainConverter.convert(repoTag)
        }
        return null
    }

    override fun findAll(): Collection<Tag> {
        val repoTags: Collection<TagEntity> = springTagRepository.findAll()
        return multipleToTagDomainConverter.convert(repoTags)
    }

    override fun deleteById(id: Long) {
        springTagRepository.deleteById(id)
    }

    override fun findBooks(tags: Collection<Tag>): Collection<Book> {
        val repoBooks: Collection<BookEntity> = springBookRepository.findByTags(toMultipleTagJpaConverter.convert(tags))
        return multipleToBookDomainConverter.convert(repoBooks)
    }
}
