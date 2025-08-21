package com.tome.bootcamp.domain.models.results

sealed interface Result<T> {
    fun isSuccess(): Boolean
}
