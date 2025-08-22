package com.tome.bootcamp.infrastructure.jpa.controllers

interface BaseController<InputDTO, OutputDTO> {
    fun getAll(): Collection<OutputDTO>

    fun getById(id: Long): OutputDTO

    fun save(newElement: InputDTO): OutputDTO

    fun deleteById(id: Long)
}
