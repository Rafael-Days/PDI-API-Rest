package com.biblioteca.autor;

import com.biblioteca.livro.GeneroLiterario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "autor_entity")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AutorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(name = "genero")
    private GeneroLiterario principalGenero;
}
