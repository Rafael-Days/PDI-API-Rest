-- AUTORES
INSERT INTO autor_entity (id, nome, genero)
VALUES (1, 'Machado de Assis', 'ROMANCE');

INSERT INTO autor_entity (id, nome, genero)
VALUES (2, 'J. R. R. Tolkien', 'FANTASIA');


-- LIVROS
INSERT INTO livro_entity
(id, nome_livro, autor_entidade_id, editora, genero_literario, qtd_disponivel)
VALUES
    (1, 'Dom Casmurro', 1, 'Principis', 'ROMANCE', 5);

INSERT INTO livro_entity
(id, nome_livro, autor_entidade_id, editora, genero_literario, qtd_disponivel)
VALUES
    (2, 'O Hobbit', 2, 'Collins', 'FANTASIA', 3);
