package com.biblioteca.exceptions;

public class AutorNotFoundException extends RuntimeException {

    public AutorNotFoundException(Long id) {
        super("Autor não encontrado com ID: " + id);
    }
}