package com.tome.bootcamp.application.services.delete

interface DeleteService<OutputDTO> {
    fun delete(id: Long): OutputDTO
}
