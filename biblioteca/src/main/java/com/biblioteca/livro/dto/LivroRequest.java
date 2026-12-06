package com.biblioteca.livro.dto;

import com.biblioteca.autor.AutorResponse;
import com.biblioteca.livro.GeneroLiterario;

public record LivroRequest(
        Long id,
        String nomeLivro,
        AutorResponse autor,
        GeneroLiterario genero,
        Integer qtdDisponivel
) {
}
