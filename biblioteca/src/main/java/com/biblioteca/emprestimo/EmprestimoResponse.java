package com.biblioteca.emprestimo;

import com.biblioteca.cliente.dto.ClienteResponse;
import com.biblioteca.livro.dto.LivroResponse;

import java.time.LocalDateTime;

public record EmprestimoResponse(
        LivroResponse livro,
        ClienteResponse cliente,
        LocalDateTime dataEmprestimo,
        LocalDateTime dataDevolucao
) {
}
