package com.tome.bootcamp.infrastructure.jpa.controllers.book

import com.tome.bootcamp.application.services.create.CreateService
import com.tome.bootcamp.application.services.delete.DeleteService
import com.tome.bootcamp.application.services.dtos.CreateBookDto
import com.tome.bootcamp.application.services.dtos.ReadBookDto
import com.tome.bootcamp.application.services.dtos.UpdateBookDto
import com.tome.bootcamp.application.services.read.book.BookReadService
import com.tome.bootcamp.application.services.update.UpdateService
import com.tome.bootcamp.infrastructure.jpa.controllers.BaseController
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/books")
class BookController(
    private val createBookService: CreateService<CreateBookDto, ReadBookDto>,
    private val readBookService: BookReadService,
    private val updateBookService: UpdateService<Long, UpdateBookDto, ReadBookDto>,
    private val deleteBookService: DeleteService<Long>,
) : BaseController<CreateBookDto, ReadBookDto> {
    @GetMapping
    override fun getAll(): Collection<ReadBookDto> = readBookService.readAll()

    @GetMapping("/{id}")
    override fun getById(
        @PathVariable id: Long,
    ): ReadBookDto {
        val data: ReadBookDto =
            readBookService.readById(id) ?: throw NoSuchElementException("Not found book with id=$id")
        return data
    }

    @GetMapping(params = ["search"])
    fun searchByNameIsbnOrAuthor(
        @RequestParam search: String?,
    ): Collection<ReadBookDto> =
        if (search.isNullOrBlank()) {
            getAll()
        } else {
            println(search)
            readBookService.searchByTitleIsbnAuthor(search)
        }

    @PostMapping
    override fun save(
        @RequestBody newElement: CreateBookDto,
    ): ReadBookDto = createBookService.create(newElement)

    @PutMapping("/{id}")
    fun updateById(
        @PathVariable id: Long,
        @RequestBody newElement: UpdateBookDto,
    ): ReadBookDto = updateBookService.update(id, newElement)

    @DeleteMapping("/{id}")
    override fun deleteById(
        @PathVariable id: Long,
    ) {
        deleteBookService.delete(id)
    }
}
