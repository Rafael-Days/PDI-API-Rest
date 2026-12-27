package com.biblioteca.cliente;

import com.biblioteca.cliente.dto.ClienteRequest;
import com.biblioteca.cliente.dto.ClienteResponse;
import com.biblioteca.exceptions.ClienteNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {
    private final ClienteRepository repository;
    private final ClienteMapper mapper;

    public ClienteResponse consultar(Long id) {
        ClienteEntity cliente = repository.findById(id)
                .orElseThrow(() -> new ClienteNotFoundException(id));

        return mapper.toResponse(cliente);
    }

    public List<ClienteResponse> consultarClientes() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public ClienteResponse cadastrar(ClienteRequest request) {
        ClienteEntity cliente = mapper.toEntity(request);
        ClienteEntity salvo = repository.save(cliente);

        return mapper.toResponse(salvo);
    }

    public void deletar(Long id) {
        ClienteEntity cliente = repository.findById(id)
                .orElseThrow(() -> new ClienteNotFoundException(id));

        repository.delete(cliente);
    }
}
