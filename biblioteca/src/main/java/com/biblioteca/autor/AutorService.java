package com.biblioteca.autor;

import com.biblioteca.autor.dto.AutorRequest;
import com.biblioteca.autor.dto.AutorResponse;
import com.biblioteca.exceptions.AutorNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AutorService {

    private final AutorMapper mapper;
    private final AutorRepository repository;

    public AutorResponse consultar(Long id){
        AutorEntity autor = repository.findById(id)
                .orElseThrow(() -> new AutorNotFoundException(id));

        return mapper.toResponse(autor);
    }

    public List<AutorResponse> consultarAutores() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public AutorResponse cadastrar(AutorRequest request) {
        AutorEntity autor = mapper.toEntity(request);
        AutorEntity salvo = repository.save(autor);

        return mapper.toResponse(salvo);
    }
}
