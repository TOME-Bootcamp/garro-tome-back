package com.tome.bootcamp.application.services.update

interface UpdateService<IdType, InputDTO, OutputDTO> {
    fun update(
        id: IdType,
        entity: InputDTO,
    ): OutputDTO
}
