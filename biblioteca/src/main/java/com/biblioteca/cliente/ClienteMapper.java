package com.biblioteca.cliente;

import com.biblioteca.cliente.dto.ClienteRequest;
import com.biblioteca.cliente.dto.ClienteResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ClienteMapper {

    @Mapping(target = "id", ignore = true)
    ClienteEntity toEntity(ClienteRequest request);

    ClienteResponse toResponse(ClienteEntity entity);
}
