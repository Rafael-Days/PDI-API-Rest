package com.biblioteca.livro;

import com.biblioteca.livro.dto.LivroRequest;
import com.biblioteca.livro.dto.LivroResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LivroMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "autor", ignore = true)
    LivroEntity toEntity(LivroRequest request);

    LivroResponse toResponse(LivroEntity entity);
}