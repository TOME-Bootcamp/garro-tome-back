package com.tome.bootcamp.infrastructure.jpa.config.converters.tag

import com.tome.bootcamp.application.services.converter.fromDto.TagCreateDtoConverter
import com.tome.bootcamp.application.services.converter.fromDto.TagReadDtoConverter
import com.tome.bootcamp.application.services.converter.fromDto.TagUpdateDtoConverter
import com.tome.bootcamp.application.services.converter.fromModel.TagModelConverter
import com.tome.bootcamp.application.services.dtos.CreateTagDto
import com.tome.bootcamp.application.services.dtos.ReadTagDto
import com.tome.bootcamp.application.services.dtos.UpdateTagDto
import com.tome.bootcamp.domain.models.tag.Tag
import com.tome.bootcamp.domain.services.BaseConverter
import com.tome.bootcamp.domain.services.UpdateConverter
import com.tome.bootcamp.infrastructure.jpa.config.converters.ConverterConfig
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class TagConverterConfig : ConverterConfig<CreateTagDto, ReadTagDto, UpdateTagDto, Tag> {
    @Bean("createDtoToTagConverter")
    override fun createDtoConverter(): BaseConverter<CreateTagDto, Tag> = TagCreateDtoConverter()

    @Bean("readDtoToTagConverter")
    override fun readDtoConverter(): BaseConverter<ReadTagDto, Tag> = TagReadDtoConverter()

    @Bean("updateDtoToTagConverter")
    override fun updateDtoConverter(): UpdateConverter<UpdateTagDto, Tag> = TagUpdateDtoConverter()

    @Bean("authorToReadDtoConverter")
    override fun modelConverter(): BaseConverter<Tag, ReadTagDto> = TagModelConverter()
}
