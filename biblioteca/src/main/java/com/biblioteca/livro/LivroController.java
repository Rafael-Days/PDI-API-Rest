package com.biblioteca.livro;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/livro")
@RequiredArgsConstructor
public class LivroController {

    private final LivroService service;

    @GetMapping("/{id}")
    public ResponseEntity<Optional<LivroEntity>> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.consultar(id));
    }
}
