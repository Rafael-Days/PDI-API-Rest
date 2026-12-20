package com.biblioteca.livro;

import com.biblioteca.livro.dto.LivroRequest;
import com.biblioteca.livro.dto.LivroResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livro")
@RequiredArgsConstructor
public class LivroController {

    private final LivroService service;

    @GetMapping("/{id}")
    public ResponseEntity<LivroResponse> getBook(@PathVariable Long id) {
        return ResponseEntity.ok(service.consultar(id));
    }

    @GetMapping
    public ResponseEntity<List<LivroResponse>> getBooks() {
        return ResponseEntity.ok(service.consultarLivros());
    }

    @PostMapping("/cadastrar")
    public ResponseEntity<LivroResponse> postBook(
            @RequestBody LivroRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.cadastrar(request));
    }
    //refatorar nome do patch
    @PatchMapping("/atualizar/{id}")
    public ResponseEntity<LivroResponse> patchBook(@PathVariable Long id, @RequestBody  Integer qtdDisponivel){
        return ResponseEntity.ok(service.atualizarLivro(id, qtdDisponivel));
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
