-- AUTORES
INSERT INTO autor_entity (id, nome, genero)
VALUES
    (1, 'Machado de Assis', 'ROMANCE'),
    (2, 'J. R. R. Tolkien', 'FANTASIA'),
    (3, 'Gógol', 'ROMANCE');


-- LIVROS
INSERT INTO livro_entity
(id, titulo, autor_entidade_id, editora, genero, qtd_disponivel)
VALUES
    (1, 'Dom Casmurro', 1, 'Principis', 'ROMANCE', 5),
    (2, 'O Hobbit', 2, 'Collins', 'FANTASIA', 3);


-- REINICIAR IDENTIDADES
ALTER TABLE autor_entity ALTER COLUMN id RESTART WITH 4;
ALTER TABLE livro_entity ALTER COLUMN id RESTART WITH 3;