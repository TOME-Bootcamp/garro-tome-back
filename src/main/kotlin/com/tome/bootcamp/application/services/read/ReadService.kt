package com.tome.bootcamp.application.services.read

import com.tome.bootcamp.domain.model.results.Result

interface ReadService {
    fun readById(id: Long): Result

    fun readAll(): Result
}
