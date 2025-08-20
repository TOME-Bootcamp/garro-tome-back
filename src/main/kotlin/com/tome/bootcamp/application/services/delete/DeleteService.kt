package com.tome.bootcamp.application.services.delete

import com.tome.bootcamp.domain.model.results.Result

interface DeleteService {
    fun delete(id: Long): Result
}
