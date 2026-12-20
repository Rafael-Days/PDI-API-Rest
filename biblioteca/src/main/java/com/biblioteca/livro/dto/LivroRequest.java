package com.biblioteca.livro.dto;

import com.biblioteca.livro.Genero;

public record LivroRequest(
        Long id,
        String titulo,
        Long autorId,
        Genero genero,
        Integer qtdDisponivel
) {
}
