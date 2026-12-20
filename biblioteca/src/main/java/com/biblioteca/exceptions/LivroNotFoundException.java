package com.biblioteca.exceptions;

public class LivroNotFoundException extends RuntimeException {

    public LivroNotFoundException(Long id) {
        super("Livro não encontrado com ID: " + id);
    }
}