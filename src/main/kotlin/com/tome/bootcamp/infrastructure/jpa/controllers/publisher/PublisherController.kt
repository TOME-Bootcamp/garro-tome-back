package com.tome.bootcamp.infrastructure.jpa.controllers.publisher

import com.tome.bootcamp.application.services.create.CreateService
import com.tome.bootcamp.application.services.delete.DeleteService
import com.tome.bootcamp.application.services.dtos.CreatePublisherDto
import com.tome.bootcamp.application.services.dtos.ReadPublisherDto
import com.tome.bootcamp.application.services.dtos.UpdatePublisherDto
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
@RequestMapping("/publishers")
class PublisherController(
    private val createPublisherService: CreateService<CreatePublisherDto, ReadPublisherDto>,
    private val readPublisherService: ReadService<Long, ReadPublisherDto>,
    private val updatePublisherService: UpdateService<Long, UpdatePublisherDto, ReadPublisherDto>,
    private val deletePublisherService: DeleteService<Long>,
) : BaseController<CreatePublisherDto, ReadPublisherDto> {
    @GetMapping
    override fun getAll(): Collection<ReadPublisherDto> = readPublisherService.readAll()

    @GetMapping("/{id}")
    override fun getById(
        @PathVariable id: Long,
    ): ReadPublisherDto {
        val data: ReadPublisherDto =
            readPublisherService.readById(id) ?: throw NoSuchElementException("Not found publisher with id=$id")
        return data
    }

    @PostMapping
    override fun save(
        @RequestBody newElement: CreatePublisherDto,
    ): ReadPublisherDto = createPublisherService.create(newElement)

    @PutMapping("/{id}")
    fun updateById(
        @PathVariable id: Long,
        @RequestBody newElement: UpdatePublisherDto,
    ): ReadPublisherDto = updatePublisherService.update(id, newElement)

    @DeleteMapping("/{id}")
    override fun deleteById(
        @PathVariable id: Long,
    ) {
        deletePublisherService.delete(id)
    }
}
