# biblioteca
Sistema de biblioteca desenvolvido com Spring Boot, JPA e banco H2.

# Sistema de Biblioteca

Projeto desenvolvido com Spring Boot para gerenciamento de livros e categorias.

## Tecnologias
- Java 17
- Spring Boot
- JPA / Hibernate
- H2 Database

## Estrutura
- Categoria (id, nome)
- Livro (id, titulo, isbn, categoria)

## Relacionamento
- Livro possui relacionamento ManyToOne com Categoria

## Banco de Dados
- H2 em memória
- Console disponível em:
http://localhost:8080/h2-console

## Como rodar
```bash
mvnw spring-boot:run
