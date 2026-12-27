package com.biblioteca.autor;

import com.biblioteca.autor.dto.AutorRequest;
import com.biblioteca.autor.dto.AutorResponse;
import com.biblioteca.livro.dto.LivroResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/autor")
@RequiredArgsConstructor
public class AutorController {

    private final AutorService service;

    @GetMapping("/{id}")
    public ResponseEntity<AutorResponse> getAuthor(@PathVariable Long id){
        return ResponseEntity.ok(service.consultar(id));
    }

    @GetMapping
    public ResponseEntity<List<AutorResponse>> getAuthors() {
        return ResponseEntity.ok(service.consultarAutores());
    }

    @PostMapping("/cadastrar")
    public ResponseEntity<AutorResponse> postAuthor(@RequestBody AutorRequest request){
        return ResponseEntity.ok(service.cadastrar(request));
    }
}
