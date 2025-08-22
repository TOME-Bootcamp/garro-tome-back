package com.tome.bootcamp.infrastructure.jpa.config.services

import com.tome.bootcamp.application.services.create.CreateService
import com.tome.bootcamp.application.services.delete.DeleteService
import com.tome.bootcamp.application.services.read.ReadService
import com.tome.bootcamp.application.services.update.UpdateService

interface ServiceConfig<IdType, CreateDTO, ReadDTO, UpdateDTO> {
    fun createService(): CreateService<CreateDTO, ReadDTO>

    fun readService(): ReadService<IdType, ReadDTO>

    fun updateService(): UpdateService<IdType, UpdateDTO, ReadDTO>

    fun deleteService(): DeleteService<IdType>
}
