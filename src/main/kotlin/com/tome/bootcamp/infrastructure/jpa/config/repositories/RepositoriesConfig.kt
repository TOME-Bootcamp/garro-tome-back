package com.tome.bootcamp.infrastructure.jpa.config.repositories

import com.tome.bootcamp.domain.models.repositories.Repository

interface RepositoriesConfig<RepoType> {
    fun create(): Repository<RepoType>
}
