# API Catálogo de Produtos

API REST para cadastrar, consultar, atualizar e excluir produtos (projeto 01 da trilha prática DevForce).
Cada produto tem id, nome, categoria e preço.

## Funcionalidades

- Cadastro de produto (nome e categoria obrigatórios, preço maior que zero)
- Consulta por id (404 se não existir)
- Atualização e exclusão
- Listagem com filtro por categoria, paginação e ordenação por nome ou preço
- Tratamento centralizado de erros com corpo padronizado
- Documentação interativa com Swagger/OpenAPI

## Tecnologias

Java 21, Spring Boot, Spring Web, Spring Data JPA, Bean Validation, MapStruct,
Lombok, PostgreSQL, springdoc-openapi.

## Pré-requisitos

- JDK 21
- PostgreSQL 14+ rodando localmente
- Maven (opcional: o projeto traz o Maven Wrapper)

## Configuração do banco

1. Crie o banco:
   ```sql
   CREATE DATABASE catalogo_produtos;
   ```
2. O `application.yaml` usa as variáveis de ambiente `DB_USER` (padrão `postgres`)
   e `DB_PASSWORD`. Defina a sua senha antes de executar:
   - Windows (PowerShell): `$env:DB_PASSWORD="sua_senha"`
   - Linux/Mac: `export DB_PASSWORD=sua_senha`
3. A tabela `produtos` é criada automaticamente na primeira execução
   e populada com 15 produtos de exemplo (`data.sql`).

## Como executar

```bash
git clone URL_DO_REPOSITORIO
cd catalogo_produtos
```

Windows: `.\mvnw.cmd spring-boot:run`
Linux/Mac: `./mvnw spring-boot:run`

A aplicação sobe em `http://localhost:8080`.

## Swagger UI

Acesse `http://localhost:8080/swagger-ui/index.html`.

## Endpoints

| Método | Rota             | Descrição                               | Sucesso |
|--------|------------------|-----------------------------------------|---------|
| POST   | `/produtos`      | Cadastra produto                        | 201     |
| GET    | `/produtos`      | Lista com filtro, paginação e ordenação | 200     |
| GET    | `/produtos/{id}` | Busca por id                            | 200     |
| PUT    | `/produtos/{id}` | Atualiza produto                        | 200     |
| DELETE | `/produtos/{id}` | Exclui produto                          | 204     |

Parâmetros da listagem: `categoria`, `page` (começa em 0), `size` (máx. 50),
`sort` (`nome` ou `preco`). Exemplo:
`GET /produtos?categoria=Periféricos&page=0&size=5&sort=preco,desc`

## Exemplo de erro

```json
{
  "status": 400,
  "mensagem": "Dados inválidos",
  "campos": { "preco": "O preço deve ser maior que zero" },
  "timestamp": "2026-12-20T10:00:00Z"
}
```

## Códigos HTTP

200 consulta/atualização, 201 criação, 204 exclusão, 400 dados inválidos,
404 produto inexistente, 409 violação de integridade, 500 erro inesperado.