package com.biblioteca.cliente.dto;

import com.biblioteca.livro.Genero;

public record ClienteRequest(
        String nome,
        Genero generoFavorito, //Todo: verificar porque esse valor sempre retorna null
        Boolean temEmprestimo
) {
}
