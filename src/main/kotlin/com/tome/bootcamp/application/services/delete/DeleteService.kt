package com.tome.bootcamp.application.services.delete

interface DeleteService<IdType> {
    fun delete(id: IdType): IdType
}
