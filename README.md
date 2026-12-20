# 🛒 Produtos e Categorias API

API REST desenvolvida em **Java 17** com **Spring Boot**, **Gradle**, **PostgreSQL**, **MapStruct** e **Swagger/OpenAPI** como solução para o **Desafio 4 — CRUD com PostgreSQL**.

A aplicação gerencia **Categorias** e **Produtos** relacionados (`@ManyToOne`), com validações de entrada e tratamento global de exceções.

---

## 🛠️ Tecnologias Utilizadas

- **Java 17**
- **Spring Boot** (Spring Web, Spring Data JPA, Validation)
- **Gradle**
- **PostgreSQL**
- **MapStruct** & **Lombok**
- **SpringDoc OpenAPI / Swagger UI**

---

## 🚀 Como Executar

1. Crie o banco **`produtos_db`** no PostgreSQL.
2. Confira as credenciais em `src/main/resources/application.properties`.
3. Execute a aplicação:
   ```bash
   # Windows
   .\gradlew.bat bootRun

   # Linux / Mac
   ./gradlew bootRun
   ```
4. Acesse o **Swagger UI** em: `http://localhost:8080/swagger-ui.html`

---

## 📌 Endpoints Principais

### Categorias (`/api/categorias`)
- `POST /api/categorias` — Cadastrar categoria
- `GET /api/categorias` — Listar categorias
- `GET /api/categorias/{id}` — Buscar categoria por ID
- `PUT /api/categorias/{id}` — Atualizar categoria
- `DELETE /api/categorias/{id}` — Deletar categoria

### Produtos (`/api/produtos`)
- `POST /api/produtos` — Cadastrar produto vinculado a uma categoria
- `GET /api/produtos` — Listar produtos
- `GET /api/produtos/{id}` — Buscar produto por ID
- `PUT /api/produtos/{id}` — Atualizar produto
- `DELETE /api/produtos/{id}` — Deletar produto