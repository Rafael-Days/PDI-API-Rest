package com.biblioteca.autor;

import com.biblioteca.autor.dto.AutorRequest;
import com.biblioteca.autor.dto.AutorResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AutorMapper {

    @Mapping(target = "id", ignore = true)
    AutorEntity toEntity(AutorRequest request);

    AutorResponse toResponse(AutorEntity entity);
}
