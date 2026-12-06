package com.biblioteca.livro;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LivroService {

    private final LivroRepository repository;

    public Optional<LivroEntity> consultar(Long livroId){
        return repository.findById(livroId);
    }

//    public LivroEntity cadastrar(LivroRequest request) {
//        LivroEntity livro = new LivroEntity();
//        livro.setTitulo(request.titulo());
//
//        return repository.save(livro);
//    }
}
