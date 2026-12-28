# AlertaAbrigo - Plataforma de Gestao de Crises e Abrigos de Emergencia

Projeto de utilidade publica desenvolvido em **Java 21** e **Spring Boot 3**, seguindo **Clean Architecture (Hexagonal)**, **SOLID** e o fluxo do squad multiagentes (`Orquestrador`, `Executor`, `Examinador`, `Auditor`) definido em `erica-java-agent`.

**Autora:** Erica Leandra Da Silva  
**Versao:** 1.0.0

## Arquitetura

- `domain/`: 100% Java puro (zero dependencias de framework). Contem as entidades ricas (`Alerta`, `Abrigo`), tipos selados (`StatusAlerta` - State Pattern), excecoes de dominio e portas de saida (`AlertaRepositoryPort`, `AbrigoRepositoryPort`, `NotificadorEmergenciaPort`).
- `application/`: 100% Java puro. Contem os casos de uso granulares (`EmitirAlertaUseCase`, `AtualizarStatusAlertaUseCase`, `ConsultarAlertasUseCase`, `CadastrarAbrigoUseCase`, `AlocarVagasAbrigoUseCase`, `ConsultarAbrigosUseCase`).
- `infrastructure/`: adaptadores REST, DTOs imutaveis (`record`), persistencia Spring Data JPA com H2/PostgreSQL, notificacao via log estruturado, tratamento de erros RFC 7807 (`ProblemDetail`) e configuracao IoC (`DomainConfig`).

## Endpoints RESTful

### Alertas (`/api/v1/alertas`)
| Metodo | Endpoint | Descricao |
| :--- | :--- | :--- |
| `POST` | `/api/v1/alertas` | Emite novo alerta (`201 Created` + cabecalho `Location`) |
| `GET` | `/api/v1/alertas` | Lista todos os alertas |
| `GET` | `/api/v1/alertas/{id}` | Consulta alerta por ID |
| `PATCH` | `/api/v1/alertas/{id}/status` | Transiciona status (`EM_ATENDIMENTO`, `ENCERRADO`) |

### Abrigos (`/api/v1/abrigos`)
| Metodo | Endpoint | Descricao |
| :--- | :--- | :--- |
| `POST` | `/api/v1/abrigos` | Cadastra novo abrigo (`201 Created` + cabecalho `Location`) |
| `GET` | `/api/v1/abrigos` | Lista todos os abrigos |
| `GET` | `/api/v1/abrigos/disponiveis` | Filtra abrigos abertos com vagas (`regiao`, `vagasMinimas`) |
| `GET` | `/api/v1/abrigos/{id}` | Consulta abrigo por ID |
| `PATCH` | `/api/v1/abrigos/{id}/ocupacoes` | Ocupa vagas no abrigo |
| `PATCH` | `/api/v1/abrigos/{id}/liberacoes` | Libera vagas no abrigo |

## Historico e Relatorio

Todas as alteracoes, motivos e melhorias sao mantidos em `RELATORIO_PROJETO.md`.
