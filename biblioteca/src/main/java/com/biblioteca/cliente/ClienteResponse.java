package com.biblioteca.cliente;

import com.biblioteca.livro.GeneroLiterario;

public record ClienteResponse(
        String nome,
        GeneroLiterario generoFavorito,
        Boolean temEmprestimo
) {
}
