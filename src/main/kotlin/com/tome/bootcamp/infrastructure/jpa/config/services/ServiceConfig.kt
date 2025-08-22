package com.tome.bootcamp.infrastructure.jpa.config.services

import com.tome.bootcamp.application.services.create.CreateService
import com.tome.bootcamp.application.services.delete.DeleteService
import com.tome.bootcamp.application.services.read.ReadService
import com.tome.bootcamp.application.services.update.UpdateService

interface ServiceConfig<CreateDTO, ReadDTO, UpdateDTO> {
    fun createService(): CreateService<CreateDTO, ReadDTO>

    fun readService(): ReadService<Long, ReadDTO>

    fun updateService(): UpdateService<UpdateDTO, ReadDTO>

    fun deleteService(): DeleteService<Long>
}
