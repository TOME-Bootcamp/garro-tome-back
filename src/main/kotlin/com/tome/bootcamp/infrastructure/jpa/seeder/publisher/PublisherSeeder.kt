package com.tome.bootcamp.infrastructure.jpa.seeder.publisher

import com.tome.bootcamp.infrastructure.jpa.entities.PublisherEntity
import com.tome.bootcamp.infrastructure.jpa.repositories.publisher.SpringDataPublisherRepository
import com.tome.bootcamp.infrastructure.jpa.seeder.DatabaseSeeder
import org.springframework.stereotype.Component

@Component
class PublisherSeeder(
    private val repository: SpringDataPublisherRepository,
) : DatabaseSeeder {
    override fun run(vararg args: String?) {
        if (repository.findAll().isEmpty()) {
            val publishers =
                setOf(
                    PublisherEntity(name = "William Morrow"),
                    PublisherEntity(name = "Atria Books"),
                    PublisherEntity(name = "Tor Books"),
                    PublisherEntity(name = "Ace"),
                    PublisherEntity(name = "Warner Books"),
                    PublisherEntity(name = "Dragonsteel Entertainment"),
                )
            for (publisher in publishers) {
                repository.save(publisher)
                println("Seeded $publisher")
            }
            println("Seeded ${publishers.size} publishers")
        } else {
            println("Database already seeded, skipping")
        }
    }

    override fun getOrder(): Int = 1
}
