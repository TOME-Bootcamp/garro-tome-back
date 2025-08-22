package com.tome.bootcamp.application.services.update

interface UpdateService<InputDTO, OutputDTO> {
    fun update(
        id: Long,
        entity: InputDTO,
    ): OutputDTO
}
