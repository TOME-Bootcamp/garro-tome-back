package com.tome.bootcamp.application.services.create

import com.tome.bootcamp.domain.models.results.Result

interface CreateService<InputDTO, OutputDTO> {
    fun create(dtoEntity: InputDTO): Result<OutputDTO>
}
