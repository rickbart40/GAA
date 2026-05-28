# Change Log - Backend - 21/05/2026

## Mudanças gerais

- Adicionado tratamento global de exceções para a API;
- Implementadas constraints adicionais no banco de dados;
- Adicionados timestamps automáticos para entidades;
- Implementada paginação no endpoint de voluntários;
- Adicionada dependência do Swagger/OpenAPI para documentação da API.

---

## Novo pacote: exception

Foi criado um pacote chamado `exception` para centralizar o tratamento de erros da aplicação.

### Arquivos adicionados

#### ApiErrorException

Responsável por:
- Lidar com erros genéricos da API.

#### BusinessException

Responsável por:
- Validação adicional das regras de serviço caso as mesmas falhem.

#### GlobalExceptionHandler

Responsável por:
- Tratar erros de validação;
- Tratar entidades não encontradas;
- Padronizar respostas de erro da API.

#### ResourceNotFoundException

Responsável por:
- Representar erros de recurso não encontrado;
- Melhorar organização do backend.

#### ValidationException

Responsável por:
- Resposta adicional a insersão de dados inválidos que possam "escapar" da validação.
---

## Mudanças em Voluntario

### Constraints adicionadas

- Campo `cpf` definido como único e obrigatório no banco;
- Campo `nome` definido como obrigatório no banco.

### Timestamps automáticos

Campos adicionados:
- dataCriacao
- dataAtualizacao

Métodos adicionados:
- `@PrePersist`
- `@PreUpdate`

---

## Mudanças em VoluntarioController

### Paginação adicionada

O endpoint `GET /voluntarios` agora aceita:
- page
- size

Exemplo:
`/voluntarios?page=0&size=10`

### Validação adicionada

Foi adicionado `@Valid` nos endpoints de escrita.

---

## Mudanças em VoluntarioService

- Implementação de paginação utilizando `Pageable`;
- Substituição de `RuntimeException` por `ResourceNotFoundException`.

---

## Swagger/OpenAPI

Dependência adicionada:
`springdoc-openapi-starter-webmvc-ui`

Acesso esperado:
`/swagger-ui.html`
