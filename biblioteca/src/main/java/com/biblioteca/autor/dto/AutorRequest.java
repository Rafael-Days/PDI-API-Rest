package com.biblioteca.autor.dto;

import com.biblioteca.livro.Genero;

public record AutorRequest (
        String nome,
        Genero principalGenero
){
}
