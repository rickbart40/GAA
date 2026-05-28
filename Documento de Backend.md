# Arquitetura do Backend

## Sistema ONG Grupo Amparo e Alívio

---

# 1. Objetivo do Documento

Este documento descreve a estrutura atual do backend do sistema desenvolvido para a ONG Grupo Amparo e Alívio.

A documentação foi atualizada com base na implementação atual do projeto Spring Boot presente no repositório.

O backend é responsável por:

- Gerenciamento de voluntários
- Cadastro de contatos
- Cadastro de endereços
- Controle de disponibilidade
- Organização de áreas de atuação
- Aplicação de regras de negócio
- Validação de dados
- Tratamento global de exceções
- Exposição de endpoints REST

---

# 2. Arquitetura Geral do Sistema

O sistema segue o padrão de arquitetura em camadas.

## Camadas da aplicação

### Controller
Responsável por:

- Receber requisições HTTP
- Validar dados de entrada
- Retornar respostas da API

### Service
Responsável por:

- Regras de negócio
- Persistência controlada de dados
- Busca e atualização de entidades
- Tratamento de operações do sistema

### Repository
Responsável por:

- Comunicação com o banco de dados
- Operações CRUD
- Consultas utilizando Spring Data JPA

### Model (Entity)
Responsável por:

- Representação das tabelas do banco
- Relacionamentos entre entidades
- Regras estruturais dos dados

### DTO
Responsável por:

- Transferência controlada de dados
- Validações específicas de entrada
- Redução da exposição direta das entidades

### Exception Handler
Responsável por:

- Tratamento padronizado de erros
- Retorno de mensagens amigáveis para a API

---

# 3. Tecnologias Utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java | Linguagem principal |
| Spring Boot | Framework backend |
| Spring Web | Construção da API REST |
| Spring Data JPA | Persistência de dados |
| Hibernate | ORM |
| MySQL | Banco de dados |
| Jakarta Validation | Validação automática |
| Lombok | Redução de código boilerplate |
| Maven | Gerenciamento de dependências |

---

# 4. Estrutura Atual do Projeto

```text
src/main/java/com/gaa/backend
│
├── controller
├── dto
│   ├── request
│   └── response
├── enums
├── exception
├── mapper
├── model
├── repository
├── service
└── BackendApplication
```

## Estrutura implementada atualmente

### Controllers implementados

- AreaAtuacaoController
- ContatoController
- DisponibilidadeController
- EnderecoController
- VoluntarioController

### Services implementados

- AreaAtuacaoService
- ContatoService
- DisponibilidadeService
- EnderecoService
- VoluntarioService

### Mappers implementados

- AreaAtuacaoMapper
- ContatoMapper
- DisponibilidadeMapper
- EnderecoMapper
- VoluntarioMapper

### DTOs organizados por responsabilidade

#### Request DTOs

- AreaAtuacaoRequestDTO
- ContatoRequestDTO
- DisponibilidadeRequestDTO
- EnderecoRequestDTO
- VoluntarioRequestDTO

#### Response DTOs

- AreaAtuacaoResponseDTO
- ContatoResponseDTO
- DisponibilidadeResponseDTO
- EnderecoResponseDTO
- VoluntarioResponseDTO

### Exceptions implementadas

- ApiErrorResponse
- BusinessException
- ValidationException
- ResourceNotFoundException
- GlobalExceptionHandler

---

# 5. Entidades do Sistema

## Voluntario

Entidade principal do sistema.

Representa os especialistas voluntários cadastrados.

### Principais atributos

- id
- nome
- profissao
- cpf
- rg
- registroConselho
- tipoConselho
- horasSemanaisDisponiveis
- status
- dataCadastro
- dataCriacao
- dataAtualizacao

### Relacionamentos

| Relacionamento | Tipo |
|---|---|
| contatos | OneToMany |
| enderecos | OneToMany |
| disponibilidades | OneToMany |
| areasAtuacao | ManyToMany |

### Funcionalidades implementadas

- Cadastro completo
- Atualização
- Exclusão
- Busca por ID
- Paginação
- Controle de timestamps automáticos
- Controle de status

---

## Contato

Responsável por armazenar os meios de contato do voluntário.

### Atributos

- id
- contato
- tipo
- descricao

### Enum utilizado

TipoContato:

- EMAIL
- TELEFONE
- OUTRO

### Relacionamento

- Muitos contatos pertencem a um voluntário

---

## Endereco

Responsável por armazenar localizações vinculadas ao voluntário.

### Atributos

- id
- cep
- logradouro
- bairro
- cidade
- numero
- complemento
- estado

### Enum utilizado

Estado:

- Todas as siglas oficiais brasileiras

### Relacionamento

- Muitos endereços pertencem a um voluntário

---

## Disponibilidade

Responsável por armazenar horários disponíveis do voluntário.

### Atributos

- id
- diaSemana
- horario

### Enum utilizado

DiaSemana:

- SEGUNDA
- TERCA
- QUARTA
- QUINTA
- SEXTA

### Relacionamento

- Muitas disponibilidades pertencem a um voluntário

---

## AreaAtuacao

Responsável por organizar as especialidades dos voluntários.

### Atributos

- id
- nomeArea

### Exemplos

- Psicologia
- Direito
- Assistência Social
- Nutrição

---

# 6. Relacionamentos do Banco

## Voluntario -> Contato

Relação:

- OneToMany

Um voluntário pode possuir vários contatos.

---

## Voluntario -> Endereco

Relação:

- OneToMany

Um voluntário pode possuir vários endereços.

---

## Voluntario -> Disponibilidade

Relação:

- OneToMany

Um voluntário pode possuir vários horários disponíveis.

---

## Voluntario -> AreaAtuacao

Relação:

- ManyToMany

Tabela intermediária:

```text
area_voluntario
```

---

# 7. Camada Controller

A aplicação possui controllers independentes para cada entidade principal.

## Controllers disponíveis

| Controller | Endpoint Base |
|---|---|
| VoluntarioController | /voluntarios |
| ContatoController | /contatos |
| EnderecoController | /enderecos |
| DisponibilidadeController | /disponibilidades |
| AreaAtuacaoController | /areas-atuacao |

## Funcionalidades implementadas

- CRUD completo
- Respostas REST padronizadas
- Integração com camada Service
- Validação automática com @Valid
- Suporte a paginação
- Suporte a CORS

## Principais endpoints

### Voluntários

| Método | Endpoint |
|---|---|
| GET | /voluntarios |
| GET | /voluntarios/{id} |
| POST | /voluntarios |
| PUT | /voluntarios/{id} |
| DELETE | /voluntarios/{id} |

### Contatos

| Método | Endpoint |
|---|---|
| GET | /contatos |
| GET | /contatos/{id} |
| POST | /contatos |
| PUT | /contatos/{id} |
| DELETE | /contatos/{id} |

### Endereços

| Método | Endpoint |
|---|---|
| GET | /enderecos |
| GET | /enderecos/{id} |
| POST | /enderecos |
| PUT | /enderecos/{id} |
| DELETE | /enderecos/{id} |

### Disponibilidades

| Método | Endpoint |
|---|---|
| GET | /disponibilidades |
| GET | /disponibilidades/{id} |
| POST | /disponibilidades |
| PUT | /disponibilidades/{id} |
| DELETE | /disponibilidades/{id} |

### Áreas de Atuação

| Método | Endpoint |
|---|---|
| GET | /areas-atuacao |
| GET | /areas-atuacao/{id} |
| POST | /areas-atuacao |
| PUT | /areas-atuacao/{id} |
| DELETE | /areas-atuacao/{id} |

---

# 8. Camada Service

## VoluntarioService

Responsável pelas regras de negócio do voluntário.

### Operações implementadas

- listarTodos
- buscarPorId
- salvar
- atualizar
- deletar

### Responsabilidades

- Persistência controlada
- Busca segura de registros
- Atualização de dados
- Integração com Repository

---

# 9. Camada Repository

Repositórios implementados:

| Repository |
|---|
| VoluntarioRepository |
| ContatoRepository |
| EnderecoRepository |
| DisponibilidadeRepository |
| AreaAtuacaoRepository |

Todos utilizam:

```java
JpaRepository
```

---

# 10. DTOs

O projeto utiliza separação entre DTOs de entrada e saída.

## Request DTOs

Responsáveis por receber dados enviados pelo frontend.

### DTOs implementados

- VoluntarioRequestDTO
- ContatoRequestDTO
- EnderecoRequestDTO
- DisponibilidadeRequestDTO
- AreaAtuacaoRequestDTO

## Response DTOs

Responsáveis por padronizar os retornos da API.

### DTOs implementados

- VoluntarioResponseDTO
- ContatoResponseDTO
- EnderecoResponseDTO
- DisponibilidadeResponseDTO
- AreaAtuacaoResponseDTO

## Benefícios da utilização de DTOs

- Evita exposição direta das entidades
- Facilita manutenção
- Permite validações específicas
- Padroniza respostas da API
- Facilita integração com frontend

---

# 11. Validações Implementadas

A aplicação utiliza Jakarta Validation.

### Principais anotações utilizadas

| Anotação | Função |
|---|---|
| @NotBlank | Campo obrigatório |
| @NotNull | Valor obrigatório |
| @Size | Controle de tamanho |
| @Min | Valor mínimo |

---

# 12. Tratamento Global de Exceções

## GlobalExceptionHandler

Responsável por centralizar erros da aplicação.

### Exceptions implementadas

| Exception |
|---|
| ResourceNotFoundException |
| ValidationException |
| BusinessException |

### Classe de resposta padronizada

- ApiErrorResponse

### Benefícios

- Respostas padronizadas
- Melhor integração com frontend
- Facilidade de manutenção
- Centralização de erros
- Melhor legibilidade da API

---

# 13. Segurança e Boas Práticas

Recursos já aplicados:

- Separação por camadas
- Uso de DTO
- Validação automática
- Controle de relacionamentos JPA
- Tratamento global de exceções
- Uso de enums para evitar valores inválidos
- Uso de timestamps automáticos

Recursos planejados:

- JWT
- Spring Security
- Criptografia de senha
- Controle de permissões
- Auditoria
- Logs centralizados

---

# 14. Estrutura REST da API

## Exemplo de cadastro de voluntário

```json
{
  "nome": "João Silva",
  "profissao": "Psicólogo",
  "cpf": "12345678900",
  "horasSemanaisDisponiveis": 10
}
```

---

# 15. Escalabilidade do Projeto

O backend foi estruturado visando crescimento futuro.

### Características que favorecem expansão

- Arquitetura modular
- Separação clara de responsabilidades
- Uso de DTOs
- Uso de repositories desacoplados
- Tratamento centralizado de erros
- Estrutura preparada para autenticação
- Estrutura preparada para novas entidades

---

# 16. Melhorias Futuras

Funcionalidades previstas:

- Sistema de autenticação JWT
- Cadastro de pacientes
- Sistema de consultas
- Agenda integrada
- Upload de documentos
- Dashboard administrativo
- Logs de auditoria
- Soft delete
- Filtros avançados
- Busca dinâmica
- Documentação Swagger/OpenAPI
- Testes automatizados

---

# 17. Considerações Finais

A arquitetura atual do backend já possui:

- Estrutura completa em camadas
- CRUD completo para múltiplas entidades
- DTOs separados entre request e response
- Camada de mapeamento dedicada
- Relacionamentos JPA implementados
- Tratamento global de exceções
- Estrutura preparada para crescimento
- Código comentado e organizado
- Uso consistente de enums reutilizáveis
- Serviços desacoplados

O projeto está preparado para continuar a evolução do sistema da ONG de forma organizada, escalável e sustentável.