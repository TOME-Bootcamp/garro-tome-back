package com.tome.bootcamp.infrastructure.jpa.seeder.book

import com.tome.bootcamp.infrastructure.jpa.entities.BookEntity
import com.tome.bootcamp.infrastructure.jpa.entities.Language
import com.tome.bootcamp.infrastructure.jpa.entities.TagEntity
import com.tome.bootcamp.infrastructure.jpa.repositories.author.SpringDataAuthorRepository
import com.tome.bootcamp.infrastructure.jpa.repositories.book.SpringDataBookRepository
import com.tome.bootcamp.infrastructure.jpa.repositories.publisher.SpringDataPublisherRepository
import com.tome.bootcamp.infrastructure.jpa.repositories.tag.SpringDataTagRepository
import com.tome.bootcamp.infrastructure.jpa.seeder.DatabaseSeeder
import org.springframework.stereotype.Component
import java.time.LocalDate

@Component
class BookSeeder(
    private val bookRepo: SpringDataBookRepository,
    private val publisherRepo: SpringDataPublisherRepository,
    private val authorRepo: SpringDataAuthorRepository,
    private val tagRepo: SpringDataTagRepository,
) : DatabaseSeeder {
    override fun run(vararg args: String?) {
        if (bookRepo.findAll().isEmpty()) {
            val tags: Collection<TagEntity> = tagRepo.findAll()
            val bookTags: Map<String, List<String>> =
                mapOf(
                    Pair(
                        "The Fellowship of the Ring",
                        listOf<String>(
                            "Fantasy",
                            "Classics",
                            "Fiction",
                            "Adventure",
                            "High Fantasy",
                            "Epic Fantasy",
                            "Science Fiction Fantasy",
                            "Novels",
                        ),
                    ),
                    Pair(
                        "The Two Towers",
                        listOf<String>(
                            "Fantasy",
                            "Classics",
                            "Fiction",
                            "Adventure",
                            "High Fantasy",
                            "Epic Fantasy",
                            "Science Fiction Fantasy",
                            "Novels",
                        ),
                    ),
                    Pair(
                        "The Return of the King",
                        listOf<String>(
                            "Fantasy",
                            "Classics",
                            "Fiction",
                            "Adventure",
                            "High Fantasy",
                            "Epic Fantasy",
                            "Science Fiction Fantasy",
                            "Novels",
                        ),
                    ),
                    Pair(
                        "My Friends",
                        listOf<String>(
                            "Fiction",
                            "Contemporary",
                            "Literary Fiction",
                            "Book Club",
                            "Adult",
                            "Summer",
                            "Friendship",
                            "Adult Fiction",
                        ),
                    ),
                    Pair(
                        "Beartown",
                        listOf<String>(
                            "Fiction",
                            "Contemporary",
                            "Literary Fiction",
                            "Book Club",
                            "Adult",
                            "Summer",
                            "Friendship",
                            "Adult Fiction",
                        ),
                    ),
                    Pair(
                        "And Every Morning the Way Home Gets Longer and Longer",
                        listOf<String>(
                            "Fiction",
                            "Contemporary",
                            "Literary Fiction",
                            "Book Club",
                            "Adult",
                            "Summer",
                            "Friendship",
                            "Adult Fiction",
                        ),
                    ),
                    Pair(
                        "Tress of the Emerald Sea",
                        listOf<String>("Fantasy", "Fiction", "Romance", "Book Club", "Adventure", "High Fantasy", "Adult"),
                    ),
                    Pair(
                        "Yumi and the Nightmare Painter",
                        listOf<String>("Fantasy", "Fiction", "Romance", "Book Club", "Adventure", "High Fantasy", "Adult"),
                    ),
                    Pair(
                        "The Sunlit Man",
                        listOf<String>("Fantasy", "Fiction", "Romance", "Book Club", "Adventure", "High Fantasy", "Adult"),
                    ),
                    Pair(
                        "Dune",
                        listOf<String>(
                            "Science Fiction",
                            "Fiction",
                            "Fantasy",
                            "Science Fiction Fantasy",
                            "Classics",
                            "Novels",
                            "Adventure",
                            "Book Club",
                            "Adult",
                        ),
                    ),
                    Pair(
                        "Dune Messiah",
                        listOf<String>(
                            "Science Fiction",
                            "Fiction",
                            "Fantasy",
                            "Science Fiction Fantasy",
                            "Classics",
                            "Novels",
                            "Adventure",
                            "Book Club",
                            "Adult",
                        ),
                    ),
                    Pair(
                        "Children of Dune",
                        listOf<String>(
                            "Science Fiction",
                            "Fiction",
                            "Fantasy",
                            "Science Fiction Fantasy",
                            "Classics",
                            "Novels",
                            "Adventure",
                            "Book Club",
                            "Adult",
                        ),
                    ),
                )
            val books =
                listOf(
                    BookEntity(
                        title = "The Fellowship of the Ring",
                        isbn = "9780547928210",
                        releaseDate = LocalDate.parse("1954-07-29"),
                        pagesAmount = 407,
                        coverUrl =
                            "https://images-na.ssl-images-amazon.com/images/S/" +
                                "compressed.photo.goodreads.com/books/1651340688i/727798.jpg",
                        synopsis =
                            "The first volume in J.R.R. Tolkien's epic adventure " +
                                "THE LORD OF THE RINGS One Ring to rule them all, " +
                                "One Ring to find them, One Ring to bring them " +
                                "all and in the darkness bind them In ancient " +
                                "times the Rings of Power were crafted by the " +
                                "Elven-smiths, and Sauron, the Dark Lord, forged the One Ring, " +
                                "filling it with his own power so that he could rule" +
                                " all others. But the One Ring was taken from him, " +
                                "and though he sought it throughout Middle-earth, " +
                                "it remained lost to him. After many ages it fell into " +
                                "the hands of Bilbo Baggins, as told in The Hobbit. " +
                                "In a sleepy village in the Shire, young Frodo Baggins " +
                                "finds himself faced with an immense task, as his " +
                                "elderly cousin Bilbo entrusts the Ring to his care. " +
                                "Frodo must leave his home and make a perilous journey " +
                                "across Middle-earth to the Cracks of Doom, there to " +
                                "destroy the Ring and foil the Dark Lord in his evil purpose.",
                        language = Language.ENGLISH,
                        publisher = requireNotNull(publisherRepo.findByName(name = "William Morrow")) { "Needed publisher was not seeded" },
                        author =
                            requireNotNull(
                                authorRepo.findByNameAndSurname(name = "J.R.R.", surname = "Tolkien"),
                            ) { "Needed author was not seeded" },
                        tags = tags.filter { bookTags["The Fellowship of the Ring"]?.contains(it.name) ?: false },
                    ),
                    BookEntity(
                        title = "The Two Towers",
                        isbn = "9780261102361",
                        releaseDate = LocalDate.parse("1954-11-11"),
                        pagesAmount = 448,
                        coverUrl =
                            "https://images-na.ssl-images-amazon.com/images/S/" +
                                "compressed.photo.goodreads.com/books/1629308732i/727800.jpg",
                        synopsis =
                            "Begin your journey into Middle-earth.The inspiration" +
                                " for the upcoming original series on Prime Video, " +
                                "The Lord of the Rings: The Rings of Power." +
                                "The Two Towers is the second part of J.R.R. Tolkien’s" +
                                " epic adventure The Lord of the Rings." +
                                "One Ring to rule them all, One Ring to find them, " +
                                "One Ring to bring them all and in the darkness bind them. " +
                                "Frodo and his Companions of the Ring have been beset " +
                                "by danger during their quest to prevent the Ruling Ring " +
                                "from falling into the hands of the Dark Lord by " +
                                "destroying it in the Cracks of Doom. " +
                                "They have lost the wizard, Gandalf, in a battle in " +
                                "the Mines of Moria. And Boromir, " +
                                "seduced by the power of the Ring, tried to seize it by force." +
                                " While Frodo and Sam made their escape, " +
                                "the rest of the company was attacked by Orcs. " +
                                "Now they continue the journey alone down " +
                                "the great River Anduin—alone, that is, save for the " +
                                "mysterious creeping figure that follows wherever they go.",
                        language = Language.ENGLISH,
                        publisher = requireNotNull(publisherRepo.findByName(name = "William Morrow")) { "Needed publisher was not seeded" },
                        author =
                            requireNotNull(
                                authorRepo.findByNameAndSurname(name = "J.R.R.", surname = "Tolkien"),
                            ) { "Needed author was not seeded" },
                        tags = tags.filter { bookTags["The Two Towers"]?.contains(it.name) ?: false },
                    ),
                    BookEntity(
                        title = "The Return of the King",
                        isbn = "9780261102378",
                        releaseDate = LocalDate.parse("1955-10-20"),
                        pagesAmount = 432,
                        coverUrl =
                            "https://images-na.ssl-images-amazon.com/images/S/" +
                                "compressed.photo.goodreads.com/books/1634055544i/727810.jpg",
                        synopsis =
                            "The first volume in J.R.R. Tolkien's epic adventure THE" +
                                " LORD OF THE RINGS One Ring to rule them all, " +
                                "One Ring to find them, One Ring to bring them all and" +
                                " in the darkness bind them In ancient times the Rings " +
                                "of Power were crafted by the Elven-smiths, and Sauron," +
                                " the Dark Lord, forged the One Ring, " +
                                "filling it with his own power so that he could rule" +
                                " all others. But the One Ring was taken from him, " +
                                "and though he sought it throughout Middle-earth, it " +
                                "remained lost to him. After many ages it fell into the " +
                                "hands of Bilbo Baggins, as told in The Hobbit. " +
                                "In a sleepy village in the Shire, young Frodo Baggins " +
                                "finds himself faced with an immense task, as his" +
                                " elderly cousin Bilbo entrusts the Ring to his care. " +
                                "Frodo must leave his home and make a perilous " +
                                "journey across Middle-earth to the Cracks of Doom, " +
                                "there to destroy the Ring and foil the Dark Lord in his evil purpose.",
                        language = Language.ENGLISH,
                        publisher = requireNotNull(publisherRepo.findByName(name = "William Morrow")) { "Needed publisher was not seeded" },
                        author =
                            requireNotNull(
                                authorRepo.findByNameAndSurname(name = "J.R.R.", surname = "Tolkien"),
                            ) { "Needed author was not seeded" },
                        tags = tags.filter { bookTags["The Return of the King"]?.contains(it.name) ?: false },
                    ),
                    BookEntity(
                        title = "My Friends",
                        isbn = "9781982112820",
                        releaseDate = LocalDate.parse("2025-05-06"),
                        pagesAmount = 436,
                        coverUrl =
                            "https://images-na.ssl-images-amazon.com/images/S/" +
                                "compressed.photo.goodreads.com/books/1734625930i/217163697.jpg",
                        synopsis =
                            "\"The world is full of miracles, but none greater than " +
                                "how far a young person can be carried " +
                                "by someone else's belief in them.\" Most people don’t" +
                                " even notice them—three tiny figures sitting at the " +
                                "end of a long pier in the corner of one of the " +
                                "most famous paintings in the world. " +
                                "Most people think it’s just a depiction of a wide expanse of sea. " +
                                "But Louisa, soon to be eighteen years old and an " +
                                "aspiring artist herself, knows otherwise. " +
                                "She is determined to find out the story behind these three enigmatic figures. " +
                                "More than two decades before, in a distant seaside " +
                                "town, a group of teenagers find refuge from " +
                                "their bruising home lives by spending long summer" +
                                " days on an abandoned pier telling silly jokes, " +
                                "sharing secrets, and committing small acts of rebellion. " +
                                "These lost souls find in each other a reason " +
                                "to get up every morning, a reason to dream, a " +
                                "reason to love. Out of that summer emerges a " +
                                "transcendent work of art, a painting that, " +
                                "after a chance encounter in an alleyway, will" +
                                " unexpectedly be placed into Louisa’s care. " +
                                "She embarks on a surprise-filled cross-country" +
                                " journey to discover how the painting came to be " +
                                "and to decide what to do with it. The closer " +
                                "she gets to the painting’s birthplace, the more " +
                                "anxious she becomes about what she'll find. Louisa's" +
                                " complicated life is proof that happy endings " +
                                "are sometimes possible, but they don't always take" +
                                " the form we expect them to. " +
                                "Fredrik Backman's signature charm, humor, and attention " +
                                "to the poignant details of everyday " +
                                "life are on full display in this funny, moving novel. " +
                                "His most heartfelt and personal tale yet, " +
                                "My Friends is a stunning testament to the " +
                                "transformative, timeless power of art and friendship",
                        language = Language.ENGLISH,
                        publisher = requireNotNull(publisherRepo.findByName(name = "Atria Books")) { "Needed publisher was not seeded" },
                        author =
                            requireNotNull(
                                authorRepo.findByNameAndSurname(name = "Fredrik", surname = "Backman"),
                            ) { "Needed author was not seeded" },
                        tags = tags.filter { bookTags["My Friends"]?.contains(it.name) ?: false },
                    ),
                    BookEntity(
                        title = "Beartown",
                        isbn = "9781501160769",
                        releaseDate = LocalDate.parse("2017-04-25"),
                        pagesAmount = 418,
                        coverUrl =
                            "https://images-na.ssl-images-amazon.com/images/S/" +
                                "compressed.photo.goodreads.com/books/1525349525i/31443394.jpg",
                        synopsis =
                            "People say Beartown is finished. A tiny community " +
                                "nestled deep in the forest, it is slowly losing ground to the " +
                                "ever-encroaching trees. But down by the lake " +
                                "stands an old ice rink, built generations ago by the working " +
                                "men who founded town. And that rink is the " +
                                "reason people in Beartown believe tomorrow will be better than " +
                                "today. Their junior hockey team is about to " +
                                "compete in the national championships, and they actually have " +
                                "a shot at winning. All the hopes and dreams " +
                                "of the town now rest on the shoulders of a handful of teenage " +
                                "boys. A victory would send star player Kevin " +
                                "onto a brilliant professional future in the NHL. " +
                                "It would mean everything to Amat, a scrawny " +
                                "fifteen-year-old treated like an outcast everywhere but on " +
                                "the ice. And it would justify the choice " +
                                "that Peter, the team's general manager, and his wife, Kira, " +
                                "made to return to his hometown and raise " +
                                "their children in this beautiful but isolated place. " +
                                "Being responsible for the hopes of an entire " +
                                "town is a heavy burden, and the semifinal match is the " +
                                "catalyst for a violent act that leaves a " +
                                "young girl traumatized and a town in turmoil. " +
                                "Hers is a story no one wants to believe " +
                                "since the truth would mean the end of the dream. " +
                                "Accusations are made, and like ripples on a pond, they travel through all of " +
                                "Beartown, leaving no resident unaffected.",
                        language = Language.ENGLISH,
                        publisher = requireNotNull(publisherRepo.findByName(name = "Atria Books")) { "Needed publisher was not seeded" },
                        author =
                            requireNotNull(
                                authorRepo.findByNameAndSurname(name = "Fredrik", surname = "Backman"),
                            ) { "Needed author was not seeded" },
                        tags = tags.filter { bookTags["Beartown"]?.contains(it.name) ?: false },
                    ),
                    BookEntity(
                        title = "And Every Morning the Way Home Gets Longer and Longer",
                        isbn = "9781501160578",
                        releaseDate = LocalDate.parse("2015-08-24"),
                        pagesAmount = 97,
                        coverUrl =
                            "https://images-na.ssl-images-amazon.com/images/S/" +
                                "compressed.photo.goodreads.com/books/1472074835i/31373633.jpg",
                        synopsis =
                            "From the New York Times bestselling author of A " +
                                "Man Called Ove, My Grandmother Asked Me to Tell You She’s Sorry, " +
                                "and Britt-Marie Was Here comes an exquisitely " +
                                "moving portrait of an elderly man’s struggle to hold on to " +
                                "his most precious memories, and his family’s " +
                                "efforts to care for him even as they must find a way to " +
                                "let go. With all the same charm of his bestselling " +
                                "full-length novels, here Fredrik Backman once " +
                                "again reveals his unrivaled understanding of human" +
                                " nature and deep compassion for people in difficult " +
                                "circumstances. This is a tiny gem with a message you’ll treasure for a lifetime.",
                        language = Language.ENGLISH,
                        publisher = requireNotNull(publisherRepo.findByName(name = "Atria Books")) { "Needed publisher was not seeded" },
                        author =
                            requireNotNull(
                                authorRepo.findByNameAndSurname(name = "Fredrik", surname = "Backman"),
                            ) { "Needed author was not seeded" },
                        tags =
                            tags.filter {
                                bookTags["And Every Morning the Way Home Gets Longer and Longer"]?.contains(
                                    it.name,
                                ) ?: false
                            },
                    ),
                    BookEntity(
                        title = "Tress of the Emerald Sea",
                        isbn = "9781938570322",
                        releaseDate = LocalDate.parse("2023-01-10"),
                        pagesAmount = 443,
                        coverUrl =
                            "https://images-na.ssl-images-amazon.com/images/S/" +
                                "compressed.photo.goodreads.com/books/1672574587i/60531406.jpg",
                        synopsis =
                            "The only life Tress has known on her island home in " +
                                "an emerald-green ocean has been a simple one, with the " +
                                "simple pleasures of collecting cups brought by" +
                                " sailors from faraway lands and listening to stories told " +
                                "by her friend Charlie. But when his father " +
                                "takes him on a voyage to find a bride and disaster strikes, " +
                                "Tress must stow away on a ship and seek the " +
                                "Sorceress of the deadly Midnight Sea. Amid the spore oceans " +
                                "where pirates abound, can Tress leave her " +
                                "simple life behind and make her own place sailing a sea " +
                                "where a single drop of water can mean instant death?",
                        language = Language.ENGLISH,
                        publisher =
                            requireNotNull(
                                publisherRepo.findByName(name = "Dragonsteel Entertainment"),
                            ) { "Needed publisher was not seeded" },
                        author =
                            requireNotNull(
                                authorRepo.findByNameAndSurname(name = "Brandon", surname = "Sanderson"),
                            ) { "Needed author was not seeded" },
                        tags = tags.filter { bookTags["Tress of the Emerald Sea"]?.contains(it.name) ?: false },
                    ),
                    BookEntity(
                        title = "Yumi and the Nightmare Painter",
                        isbn = "9781938570377",
                        releaseDate = LocalDate.parse("2023-07-01"),
                        pagesAmount = 480,
                        coverUrl =
                            "https://images-na.ssl-images-amazon.com/images/S/" +
                                "compressed.photo.goodreads.com/books/1689135481i/60531416.jpg",
                        synopsis =
                            "Yumi comes from a land of gardens, meditation, and " +
                                "spirits, while Painter lives in a world of darkness, technology, " +
                                "and nightmares. When their lives suddenly become " +
                                "intertwined in strange ways, can they put aside " +
                                "their differences and work together to uncover " +
                                "the mysteries of their situation and save each " +
                                "other’s communities from certain disaster?",
                        language = Language.ENGLISH,
                        publisher =
                            requireNotNull(
                                publisherRepo.findByName(name = "Dragonsteel Entertainment"),
                            ) { "Needed publisher was not seeded" },
                        author =
                            requireNotNull(
                                authorRepo.findByNameAndSurname(name = "Brandon", surname = "Sanderson"),
                            ) { "Needed author was not seeded" },
                        tags = tags.filter { bookTags["Yumi and the Nightmare Painter"]?.contains(it.name) ?: false },
                    ),
                    BookEntity(
                        title = "The Sunlit Man",
                        isbn = "9781938570391",
                        releaseDate = LocalDate.parse("2023-10-01"),
                        pagesAmount = 447,
                        coverUrl =
                            "https://images-na.ssl-images-amazon.com/images/S/" +
                                "compressed.photo.goodreads.com/books/1696146860i/60531420.jpg",
                        synopsis =
                            "Running. Putting distance between himself and the relentless Night Brigade has been " +
                                "Nomad’s strategy for years. Staying one or two steps ahead of his pursuers " +
                                "by skipping through the Cosmere from one world to the next. " +
                                "But now, his powers too depleted to escape, Nomad finds himself trapped on " +
                                "Canticle, a planet that will kill anyone who doesn’t keep moving. " +
                                "Fleeing the fires of a sunrise that melts the very stones, he is instantly " +
                                "caught up in the struggle between a heartless tyrant and the brave rebels " +
                                "who defy him. Failure means a quick death, incinerated by the sun… or a " +
                                "lifetime as a mindless slave. Tormented by the consequences of his past, " +
                                "Nomad must fight not only for his survival―but also for his very soul.",
                        language = Language.ENGLISH,
                        publisher =
                            requireNotNull(
                                publisherRepo.findByName(name = "Dragonsteel Entertainment"),
                            ) { "Needed publisher was not seeded" },
                        author =
                            requireNotNull(
                                authorRepo.findByNameAndSurname(name = "Brandon", surname = "Sanderson"),
                            ) { "Needed author was not seeded" },
                        tags = tags.filter { bookTags["The Sunlit Man"]?.contains(it.name) ?: false },
                    ),
                    BookEntity(
                        title = "Dune",
                        isbn = "9780593099322",
                        releaseDate = LocalDate.parse("1965-06-01"),
                        pagesAmount = 658,
                        coverUrl =
                            "https://images-na.ssl-images-amazon.com/images/S/" +
                                "compressed.photo.goodreads.com/books/1555447414i/44767458.jpg",
                        synopsis =
                            "Set on the desert planet Arrakis, Dune is the story " +
                                "of the boy Paul Atreides, heir to a noble family " +
                                "tasked with ruling an inhospitable world where" +
                                " the only thing of value is the “spice” melange, a drug " +
                                "capable of extending life and enhancing consciousness." +
                                " Coveted across the known universe, melange is a " +
                                "prize worth killing for... When House Atreides is " +
                                "betrayed, the destruction of Paul’s family will set " +
                                "the boy on a journey toward a destiny greater than" +
                                " he could ever have imagined. And as he evolves " +
                                "into the mysterious man known as Muad’Dib, he will " +
                                "bring to fruition humankind’s most ancient " +
                                "and unattainable dream.",
                        language = Language.ENGLISH,
                        publisher = requireNotNull(publisherRepo.findByName(name = "Ace")) { "Needed publisher was not seeded" },
                        author =
                            requireNotNull(
                                authorRepo.findByNameAndSurname(name = "Frank", surname = "Herbert"),
                            ) { "Needed author was not seeded" },
                        tags = tags.filter { bookTags["Dune"]?.contains(it.name) ?: false },
                    ),
                    BookEntity(
                        title = "Dune Messiah",
                        isbn = "9780593098233",
                        releaseDate = LocalDate.parse("1969-07-01"),
                        pagesAmount = 336,
                        coverUrl =
                            "https://images-na.ssl-images-amazon.com/images/S/" +
                                "compressed.photo.goodreads.com/books/1577043824i/44492285.jpg",
                        synopsis =
                            "Dune Messiah continues the story of Paul Atreides, " +
                                "better known--and feared--as the man christened Muad'Dib. As " +
                                "Emperor of the Known Universe, he possesses more " +
                                "power than a single man was ever meant to wield. " +
                                "Worshipped as a religious icon by the fanatical " +
                                "Fremens, Paul faces the enmity of the political houses " +
                                "he displaced when he assumed the throne--and a " +
                                "conspiracy conducted within his own sphere of influence. " +
                                "And even as House Atreides begins to crumble " +
                                "around him from the machinations of his enemies, the true " +
                                "threat to Paul comes to his lover, Chani, " +
                                "and the unborn heir to his family's dynasty...",
                        language = Language.ENGLISH,
                        publisher = requireNotNull(publisherRepo.findByName(name = "Ace")) { "Needed publisher was not seeded" },
                        author =
                            requireNotNull(
                                authorRepo.findByNameAndSurname(name = "Frank", surname = "Herbert"),
                            ) { "Needed author was not seeded" },
                        tags = tags.filter { bookTags["Dune Messiah"]?.contains(it.name) ?: false },
                    ),
                    BookEntity(
                        title = "Children of Dune",
                        isbn = "9780593098240",
                        releaseDate = LocalDate.parse("1976-04-01"),
                        pagesAmount = 609,
                        coverUrl =
                            "https://images-na.ssl-images-amazon.com/images/S/" +
                                "compressed.photo.goodreads.com/books/1564783201i/44492286.jpg",
                        synopsis =
                            "The Children of Dune are twin siblings Leto " +
                                "and Ghanima Atreides, whose father, the Emperor Paul Muad'Dib, " +
                                "disappeared in the desert wastelands of Arrakis " +
                                "nine years ago. Like their father, the twins possess " +
                                "supernormal abilities--making them valuable to " +
                                "their manipulative aunt Alia, who rules the Empire in the " +
                                "name of House Atreides. Facing treason and " +
                                "rebellion on two fronts, Alia's rule is not absolute. The " +
                                "displaced House Corrino is plotting to regain the " +
                                "throne while the fanatical Fremen are being provoked " +
                                "into open revolt by the enigmatic figure known" +
                                " only as The Preacher. Alia believes that by obtaining the " +
                                "secrets of the twins' prophetic visions, she can " +
                                "maintain control over her dynasty. But Leto and Ghanima " +
                                "have their own plans for their visions--and their destinies....",
                        language = Language.ENGLISH,
                        publisher = requireNotNull(publisherRepo.findByName(name = "Ace")) { "Needed publisher was not seeded" },
                        author =
                            requireNotNull(
                                authorRepo.findByNameAndSurname(name = "Frank", surname = "Herbert"),
                            ) { "Needed author was not seeded" },
                        tags = tags.filter { bookTags["Children of Dune"]?.contains(it.name) ?: false },
                    ),
                )
            for (book in books) {
                bookRepo.save(book)
                println("Seeded $book")
            }
            println("Seeded ${books.size} books")
        } else {
            println("Database already seeded, skipping")
        }
    }

    override fun getOrder(): Int = 2
}
