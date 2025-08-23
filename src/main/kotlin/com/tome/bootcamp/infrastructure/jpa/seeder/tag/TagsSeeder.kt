package com.tome.bootcamp.infrastructure.jpa.seeder.tag

import com.tome.bootcamp.infrastructure.jpa.entities.TagEntity
import com.tome.bootcamp.infrastructure.jpa.repositories.tag.SpringDataTagRepository
import com.tome.bootcamp.infrastructure.jpa.seeder.DatabaseSeeder
import org.springframework.stereotype.Component

@Component
class TagsSeeder(
    private val repository: SpringDataTagRepository,
) : DatabaseSeeder {
    override fun run(vararg args: String?) {
        if (repository.findAll().isEmpty()) {
            val tags =
                setOf(
                    TagEntity(name = "Fantasy"),
                    TagEntity(name = "Classics"),
                    TagEntity(name = "Fiction"),
                    TagEntity(name = "Adventure"),
                    TagEntity(name = "High Fantasy"),
                    TagEntity(name = "Epic Fantasy"),
                    TagEntity(name = "Science Fiction Fantasy"),
                    TagEntity(name = "Novels"),
                    TagEntity(name = "Contemporary"),
                    TagEntity(name = "Literary Fiction"),
                    TagEntity(name = "Book Club"),
                    TagEntity(name = "Adult"),
                    TagEntity(name = "Summer"),
                    TagEntity(name = "Friendship"),
                    TagEntity(name = "Adult Fiction"),
                    TagEntity(name = "Epic"),
                    TagEntity(name = "Magic"),
                    TagEntity(name = "Romance"),
                    TagEntity(name = "Historical Fiction"),
                    TagEntity(name = "LGBT"),
                    TagEntity(name = "Queer"),
                    TagEntity(name = "Historical"),
                    TagEntity(name = "Mythology"),
                    TagEntity(name = "Urban Fantasy"),
                    TagEntity(name = "Science Fiction"),
                )
            for (tag in tags) {
                repository.save(tag)
                println("Seeded $tag")
            }
            println("Seeded ${tags.size} tags")
        } else {
            println("Database already seeded, skipping")
        }
    }

    override fun getOrder(): Int = 1
}
