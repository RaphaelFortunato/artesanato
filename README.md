# 📚 Artesanato API – CRUD de Produtos
<p align="left"> <img src="https://img.shields.io/badge/Java-21-007396?style=for-the-badge&logo=openjdk&logoColor=white"/> <img src="https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=for-the-badge&logo=springboot&logoColor=white"/> <img src="https://img.shields.io/badge/Spring%20Data%20JPA-ORM-6DB33F?style=for-the-badge&logo=spring&logoColor=white"/> <img src="https://img.shields.io/badge/Lombok-Enabled-BC2B2B?style=for-the-badge&logo=lombok&logoColor=white"/> <img src="https://img.shields.io/badge/Flyway-Migrations-CC0200?style=for-the-badge&logo=flyway&logoColor=white"/> <img src="https://img.shields.io/badge/PostgreSQL-9.5-316192?style=for-the-badge&logo=postgresql&logoColor=white"/> <img src="https://img.shields.io/badge/Postman-API_Testing-FF6C37?style=for-the-badge&logo=postman&logoColor=white"/> <img src="https://img.shields.io/badge/REST_API-CRUD-0A66C2?style=for-the-badge&logo=azure-api-management&logoColor=white"/> <img src="https://img.shields.io/badge/Arquitetura-Monolítica-4B5563?style=for-the-badge&logo=stackshare&logoColor=white"/> </p>

# 📖 Descrição do Projeto

A Artesanato API é uma aplicação monolítica desenvolvida em Java 21 com Spring Boot, oferecendo um CRUD completo de produtos artesanais.
Ela utiliza Spring Data JPA para persistência, Flyway para migrações de banco, Bean Validation, e PostgreSQL 9.5.

A API é totalmente REST e foi testada via Postman.

## 🏛️ Arquitetura

A aplicação segue uma arquitetura simples e direta:

Controller → Service → Repository → PostgreSQL

- API REST organizada seguindo boas práticas.

- Banco versionado com Flyway.

- Entidades com Lombok.

- Validações com Jakarta Validation.

- Estrutura monolítica simples de manter.

## 🚀 Tecnologias utilizadas

Java 21

- Spring Boot
- Spring Web
- Spring Data JPA
- Flyway
- PostgreSQL 9.5
- Lombok
- Bean Validation
- Postman

## 📂 Estrutura do Projeto

```bash
src/
└── main/
├── java/com.artesanato.artesanatoflavia
│    ├── controller
│    ├── service
│    ├── repository
│    └── model
└── resources
├── application.properties
└── db/migration
└── V1__create_table_produto.sql
```

## 🐘 Exemplo de Migração Flyway

```sql
CREATE TABLE produto (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    preco DOUBLE PRECISION NOT NULL,
    criado_em TIMESTAMP NOT NULL
);
```

## 🔥 Endpoints da API
- `POST /produtos` - Criar um novo produto.
### 📌 Criar produto
- `POST /api/produtos`

### 📌 Listar todos
- `GET /api/produtos`

### 📌 Buscar por ID
- `GET /api/produtos/{id}`

### 📌 Atualizar produto
- `PUT /api/produtos/{id}`

### 📌 Excluir
- `DELETE /api/produtos/{id}`

## 🧪 Testes com Postman

Inclui coleção configurada para testar:

- Criar
- Editar
- Buscar
- Listar
- Remover

Se quiser, posso gerar uma coleção do Postman pronta (.json) para importar.

## 📜 Licença

Este projeto é distribuído sob a licença MIT.