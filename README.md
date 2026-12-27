# PDI-API-Rest

Ordem das etapas do projeto:

- Definir escopo do projeto
- Iniciar projeto com Spring Web, Spring Data JPA, Validation, Lombok, Actuator, H2, flyway
- Estruturar projeto
- Crud de Livro, Autor, Emprétimo: Entidade Autor ex: (Lombok: @Getter, @Setter, @NoArgsConstructor, @Builder; evite @Data em entidades JPA)
- tratamento de exceções
- Documentação com swagger/openAPI
- Verificar paginação
- CASO SOBRE TEMPO: Autorização do usuario para fazer requisições

Requests:

Livro:
{
    "titulo": "Almas Mortas",
    "autorId": 3,
    "genero": "ROMANCE",
    "qtdDisponivel": 10
}

Cliente:
{
    "nome": "Nikola",
    "principalGenero": "ROMANCE",
    "temEmprestimo": false
}
