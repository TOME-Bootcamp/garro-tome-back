package com.tome.bootcamp.infrastructure.jpa.controllers.author

import com.tome.bootcamp.application.services.create.CreateService
import com.tome.bootcamp.application.services.delete.DeleteService
import com.tome.bootcamp.application.services.dtos.CreateAuthorDto
import com.tome.bootcamp.application.services.dtos.ReadAuthorDto
import com.tome.bootcamp.application.services.dtos.UpdateAuthorDto
import com.tome.bootcamp.application.services.read.ReadService
import com.tome.bootcamp.application.services.update.UpdateService
import com.tome.bootcamp.infrastructure.jpa.controllers.BaseController
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/authors")
class AuthorController(
    private val createAuthorService: CreateService<CreateAuthorDto, ReadAuthorDto>,
    private val readAuthorService: ReadService<Long, ReadAuthorDto>,
    private val updateAuthorService: UpdateService<Long, UpdateAuthorDto, ReadAuthorDto>,
    private val deleteAuthorService: DeleteService<Long>,
) : BaseController<CreateAuthorDto, ReadAuthorDto> {
    @GetMapping
    override fun getAll(): Collection<ReadAuthorDto> = readAuthorService.readAll()

    @GetMapping("/{id}")
    override fun getById(
        @PathVariable id: Long,
    ): ReadAuthorDto {
        val data: ReadAuthorDto =
            readAuthorService.readById(id) ?: throw NoSuchElementException("Not found author with id=$id")
        return data
    }

    @PostMapping
    override fun save(
        @RequestBody newElement: CreateAuthorDto,
    ): ReadAuthorDto = createAuthorService.create(newElement)

    @PutMapping("/{id}")
    fun updateById(
        @PathVariable id: Long,
        @RequestBody newElement: UpdateAuthorDto,
    ): ReadAuthorDto = updateAuthorService.update(id, newElement)

    @DeleteMapping("/{id}")
    override fun deleteById(
        @PathVariable id: Long,
    ) {
        deleteAuthorService.delete(id)
    }
}
