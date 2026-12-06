package com.biblioteca.livro;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LivroRepository extends JpaRepository<LivroEntity, Long> {

    Optional<LivroEntity> findById(Long idLivro);
}
