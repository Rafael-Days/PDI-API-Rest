package com.biblioteca.autor;

import com.biblioteca.livro.GeneroLiterario;

public record AutorResponse(
        String nome,
        GeneroLiterario principalGenero
) {
}
