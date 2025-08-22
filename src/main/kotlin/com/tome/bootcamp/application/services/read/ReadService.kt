package com.tome.bootcamp.application.services.read

interface ReadService<IdType, OutputDTO> {
    fun readById(id: IdType): OutputDTO?

    fun readAll(): Collection<OutputDTO>
}
