package com.tome.bootcamp.infrastructure.jpa.seeder.author

import com.tome.bootcamp.infrastructure.jpa.entities.AuthorEntity
import com.tome.bootcamp.infrastructure.jpa.repositories.author.SpringDataAuthorRepository
import com.tome.bootcamp.infrastructure.jpa.seeder.DatabaseSeeder
import org.springframework.stereotype.Component

@Component
class AuthorSeeder(
    private val repository: SpringDataAuthorRepository,
) : DatabaseSeeder {
    override fun run(vararg args: String?) {
        if (repository.findAll().isEmpty()) {
            val authors =
                listOf(
                    AuthorEntity(name = "J.R.R.", surname = "Tolkien"),
                    AuthorEntity(name = "Fredrik", surname = "Backman"),
                    AuthorEntity(name = "Brandon", surname = "Sanderson"),
                    AuthorEntity(name = "Frank", surname = "Herbert"),
                    AuthorEntity(name = "Taylor", surname = "Jenkins Reid"),
                    AuthorEntity(name = "Octavia E.", surname = "Butler"),
                    AuthorEntity(name = "Neil", surname = "Gaiman"),
                )
            for (author in authors) {
                repository.save(author)
                println("Seeded $author")
            }
            println("Seeded ${authors.size} authors")
        } else {
            println("Database already seeded, skipping")
        }
    }

    override fun getOrder(): Int = 1
}
