package com.biblioteca.cliente;

import com.biblioteca.livro.GeneroLiterario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ClienteEntity {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    private String nome;

    @Enumerated(EnumType.STRING)
    private GeneroLiterario generoFavorito;

    private Boolean temEmprestimo = false; //Todo: se tiver emprestimo, aparecer data de quando tem que devolver

}
