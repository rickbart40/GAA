# Change Log - Backend - 16/05/2026

## Mudanças gerais

- Alteração do tipo `long` para `Long` nos IDs das entidades, seguindo o padrão utilizado pelo JPA.

---

## Novo pacote: enums

Foi criado um novo pacote chamado `enums` para centralizar e reutilizar valores enumerados no sistema.

Caminho:
`backend/src/main/java/com.gaa.backend/model/enums`

### Enums adicionados

#### StatusVoluntario
Responsável por armazenar os possíveis status dos voluntários:
- ATIVO
- PENDENTE
- DESATIVADO

#### TipoContato
Responsável por armazenar os possíveis tipos de contato:
- TELEFONE
- EMAIL
- OUTRO

#### DiaSemana
Responsável por armazenar os dias da semana de funcionamento da organização:
- SEGUNDA
- TERCA
- QUARTA
- QUINTA
- SEXTA

#### Estado
Responsável por armazenar:
- Sigla do estado
- Nome completo do estado

Exemplos:
- SP - São Paulo
- MG - Minas Gerais
- RJ - Rio de Janeiro

O frontend poderá utilizar o atributo `nome` do enum para exibir o nome completo do estado.

---

## Repositórios criados

### AreaAtuacaoRepository

Funcionalidades:
- Verifica se já existe uma área cadastrada com o nome informado;
- Busca uma área de atuação pelo nome exato;
- Busca áreas de atuação cujo nome contenha o texto informado;
- Método recomendado para pesquisas parciais: busca por nome contendo texto.

### ContatoRepository

Funcionalidades:
- Verifica se já existe um contato cadastrado com o valor informado;
- Busca contatos cujo valor contenha o texto informado;
- Busca contatos pelo tipo informado.

### DisponibilidadeRepository

Funcionalidades:
- Busca disponibilidades em um dia específico da semana;
- Busca disponibilidades por horários exatos;
- Busca disponibilidade utilizando dia da semana e horário simultaneamente.

### EnderecoRepository

Funcionalidades:
- Busca endereços cuja cidade contenha o texto informado;
- Busca endereços cujo bairro contenha o texto informado.

### VoluntarioRepository

Funcionalidades:
- Verifica se o CPF já existe no banco;
- Verifica se o e-mail já existe no banco;
- Busca voluntários cujo CPF comece com o valor informado;
- Busca voluntários cujo nome contenha o texto informado;
- Busca voluntários cujo e-mail contenha o texto informado;
- Busca voluntários pelo status informado;
- Busca voluntários pela área de atuação.

---

## Mudanças nas entidades

### Contato

Alterações realizadas:
- Adicionado limite de 500 caracteres no campo `descricao`;
- Campo `contato` definido como único no banco.

### Endereco

Alterações realizadas:

#### Limites de caracteres adicionados

- cep: 8
- logradouro: 255
- bairro: 100
- cidade: 100
- numero: 10

#### Campo estado

- O campo `estado` foi reintroduzido devido às regras de negócio do formulário de inscrição do voluntário;
- O campo utiliza o enum `Estado` como padrão de armazenamento.
