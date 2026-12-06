package com.biblioteca.livro;

import com.biblioteca.autor.AutorEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "livro_entity")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor

public class LivroEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomeLivro;

    @ManyToOne
    @JoinColumn(name = "autor_entidade_id")
    private AutorEntity autor;

    private String editora;

    @Enumerated(EnumType.STRING)
    private GeneroLiterario generoLiterario;

    private Integer qtdDisponivel;

}
