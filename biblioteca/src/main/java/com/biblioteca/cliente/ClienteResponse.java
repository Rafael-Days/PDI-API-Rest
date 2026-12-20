package com.biblioteca.cliente;

import com.biblioteca.livro.Genero;

public record ClienteResponse(
        String nome,
        Genero generoFavorito,
        Boolean temEmprestimo
) {
}
