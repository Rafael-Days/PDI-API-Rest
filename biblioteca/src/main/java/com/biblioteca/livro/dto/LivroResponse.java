package com.biblioteca.livro.dto;

import com.biblioteca.autor.AutorResponse;
import com.biblioteca.livro.GeneroLiterario;

public record LivroResponse(
        String nomeLivro,
        AutorResponse autor,
        GeneroLiterario genero,
        Integer qtdDisponivel
) {
}
