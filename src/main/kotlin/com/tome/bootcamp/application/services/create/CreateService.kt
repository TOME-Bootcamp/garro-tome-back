package com.tome.bootcamp.application.services.create

interface CreateService<InputDTO, OutputDTO> {
    fun create(dtoEntity: InputDTO): OutputDTO
}
