package com.tome.bootcamp.domain.model.results

sealed interface Result<T> {
    fun isSuccess(): Boolean
}
