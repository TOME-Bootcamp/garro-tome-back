package com.tome.bootcamp.infrastructure.jpa.controllers.tag

import com.tome.bootcamp.application.services.create.CreateService
import com.tome.bootcamp.application.services.delete.DeleteService
import com.tome.bootcamp.application.services.dtos.CreateTagDto
import com.tome.bootcamp.application.services.dtos.ReadTagDto
import com.tome.bootcamp.application.services.dtos.UpdateTagDto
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
@RequestMapping("/tags")
class TagController(
    private val createTagService: CreateService<CreateTagDto, ReadTagDto>,
    private val readTagService: ReadService<Long, ReadTagDto>,
    private val updateTagService: UpdateService<Long, UpdateTagDto, ReadTagDto>,
    private val deleteTagService: DeleteService<Long>,
) : BaseController<CreateTagDto, ReadTagDto> {
    @GetMapping
    override fun getAll(): Collection<ReadTagDto> = readTagService.readAll()

    @GetMapping("/{id}")
    override fun getById(
        @PathVariable id: Long,
    ): ReadTagDto {
        val data: ReadTagDto =
            readTagService.readById(id) ?: throw NoSuchElementException("Not found tag with id=$id")
        return data
    }

    @PostMapping
    override fun save(
        @RequestBody newElement: CreateTagDto,
    ): ReadTagDto = createTagService.create(newElement)

    @PutMapping("/{id}")
    fun updateById(
        @PathVariable id: Long,
        @RequestBody newElement: UpdateTagDto,
    ): ReadTagDto = updateTagService.update(id, newElement)

    @DeleteMapping("/{id}")
    override fun deleteById(
        @PathVariable id: Long,
    ) {
        deleteTagService.delete(id)
    }
}
