package com.biblioteca.autor;

import com.biblioteca.livro.Genero;

public record AutorResponse(
        String nome,
        Genero principalGenero
) {
}
