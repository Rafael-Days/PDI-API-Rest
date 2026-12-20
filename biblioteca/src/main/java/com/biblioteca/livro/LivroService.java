package com.biblioteca.livro;

import com.biblioteca.autor.AutorEntity;
import com.biblioteca.autor.AutorRepository;
import com.biblioteca.exceptions.AutorNotFoundException;
import com.biblioteca.exceptions.LivroNotFoundException;
import com.biblioteca.livro.dto.LivroRequest;
import com.biblioteca.livro.dto.LivroResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LivroService {

    private final LivroRepository repository;
    private final LivroMapper mapper;
    private final AutorRepository autorRepository;

    public LivroResponse consultar(Long id) {
        LivroEntity livro = repository.findById(id)
                .orElseThrow(() -> new LivroNotFoundException(id));

        return mapper.toResponse(livro);
    }

    public List<LivroResponse> consultarLivros() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public LivroResponse cadastrar(LivroRequest request) {

        LivroEntity livro = mapper.toEntity(request);

        AutorEntity autor = autorRepository.findById(request.autorId())
                .orElseThrow(() -> new AutorNotFoundException(request.autorId()));

        livro.setAutor(autor);

        LivroEntity salvo = repository.save(livro);

        return mapper.toResponse(salvo);
    }

    public LivroResponse atualizarLivro(Long id, Integer qtdDisponivel) {
        LivroEntity livro = repository.findById(id)
                .orElseThrow(() -> new LivroNotFoundException(id));

        livro.setQtdDisponivel(qtdDisponivel);

        LivroEntity atualizado = repository.save(livro);

        return mapper.toResponse(atualizado);
    }

    public void deletar(Long id) {
        LivroEntity livro = repository.findById(id)
                .orElseThrow(() -> new LivroNotFoundException(id));

        repository.delete(livro);
    }
}
