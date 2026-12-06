package com.biblioteca.emprestimo;

import com.biblioteca.cliente.ClienteEntity;
import com.biblioteca.livro.LivroEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class EmprestimoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "livro_id")
    private LivroEntity livro;

    @OneToOne
    @JoinColumn(name = "cliente_id")
    private ClienteEntity cliente;

    private LocalDateTime dataEmprestimo;

    private LocalDateTime dataDevolucao;
}
