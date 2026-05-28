# Changelog de Refatoração

## Alterações realizadas

### Correções estruturais

- Remoção do DTO antigo VoluntarioDTO
- Correção dos DTOs, passamos a utilizar @Getter e @Setter do Lombok

### Refatoração de Controllers

- Controllers refatorados para utilização de DTO
- Introdução dos Mappers

### Padronização

- Comentários padronizados em:
  - Controllers
  - Services
  - Repositories
  - Models

### Estruturas adicionadas

mapper/
└── AreaAtuacaoMapper.java
└── ContatoMapper.java
└── DisponibilidadeMapper.java
└── EnderecoMapper.java
└── VoluntarioMapper.java