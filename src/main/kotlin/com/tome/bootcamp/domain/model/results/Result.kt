package com.tome.bootcamp.domain.model.results

sealed interface Result {
    fun isSuccess(): Boolean
}
