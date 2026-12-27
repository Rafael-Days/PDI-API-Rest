package com.biblioteca.livro.dto;

import com.biblioteca.autor.dto.AutorResponse;
import com.biblioteca.livro.Genero;

public record LivroResponse(
        String titulo,
        AutorResponse autor,
        Genero genero,
        Integer qtdDisponivel
) {
}
