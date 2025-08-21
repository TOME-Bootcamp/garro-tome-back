package com.tome.bootcamp.application.services.read

import com.tome.bootcamp.domain.model.results.Result

interface ReadService<OutputDTO> {
    fun readById(id: Long): Result<OutputDTO>

    fun readAll(): Result<Collection<OutputDTO>>
}
