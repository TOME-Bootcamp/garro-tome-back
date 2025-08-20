package com.tome.bootcamp.application.services.create

import com.tome.bootcamp.domain.model.results.Result

interface CreateService<DTO> {
    fun create(dtoEntity: DTO): Result
}
