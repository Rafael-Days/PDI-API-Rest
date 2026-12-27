package com.biblioteca.autor.dto;

import com.biblioteca.livro.Genero;

public record AutorResponse(
        String nome,
        Genero principalGenero
) {
}
