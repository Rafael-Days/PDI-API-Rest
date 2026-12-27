package com.biblioteca.cliente;

import com.biblioteca.cliente.dto.ClienteRequest;
import com.biblioteca.cliente.dto.ClienteResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cliente")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService service;

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponse> getBook(@PathVariable Long id) {
        return ResponseEntity.ok(service.consultar(id));
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponse>> getBooks() {
        return ResponseEntity.ok(service.consultarClientes());
    }

    @PostMapping("/cadastrar")
    public ResponseEntity<ClienteResponse> postBook(@RequestBody ClienteRequest request) {
        return ResponseEntity.ok(service.cadastrar(request));
    }

//    @PatchMapping("/atualizar/{id}")
//    public ResponseEntity<ClienteResponse> patchBook(@PathVariable Long id, @RequestBody  Integer qtdDisponivel){
//        return ResponseEntity.ok(service.atualizarCliente(id, qtdDisponivel));
//    } //todo: verificar se é necessário criar um patch para temEmprestimo

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
