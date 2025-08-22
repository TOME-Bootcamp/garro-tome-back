package com.tome.bootcamp.infrastructure.jpa.config.converters.author

import com.tome.bootcamp.application.services.converter.fromDto.AuthorCreateDtoConverter
import com.tome.bootcamp.application.services.converter.fromDto.AuthorReadDtoConverter
import com.tome.bootcamp.application.services.converter.fromDto.AuthorUpdateDtoConverter
import com.tome.bootcamp.application.services.converter.fromModel.AuthorModelConverter
import com.tome.bootcamp.application.services.dtos.CreateAuthorDto
import com.tome.bootcamp.application.services.dtos.ReadAuthorDto
import com.tome.bootcamp.application.services.dtos.UpdateAuthorDto
import com.tome.bootcamp.domain.models.author.Author
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.domain.services.UpdateConverter
import com.tome.bootcamp.infrastructure.jpa.config.converters.ConverterConfig
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class AuthorConverterConfig : ConverterConfig<CreateAuthorDto, ReadAuthorDto, UpdateAuthorDto, Author> {
    @Bean("createDtoToAuthorConverter")
    override fun createDtoConverter(): BaseConverter<CreateAuthorDto, Author> = AuthorCreateDtoConverter()

    @Bean("readDtoToAuthorConverter")
    override fun readDtoConverter(): BaseConverter<ReadAuthorDto, Author> = AuthorReadDtoConverter()

    @Bean("updateDtoToAuthorConverter")
    override fun updateDtoConverter(): UpdateConverter<UpdateAuthorDto, Author> = AuthorUpdateDtoConverter()

    @Bean("authorToReadDtoConverter")
    override fun modelConverter(): BaseConverter<Author, ReadAuthorDto> = AuthorModelConverter()
}
