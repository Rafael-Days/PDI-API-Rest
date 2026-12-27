package com.biblioteca.cliente.dto;

import com.biblioteca.livro.Genero;

public record ClienteResponse(
        String nome,
        Genero generoFavorito,
        Boolean temEmprestimo
) {
}
