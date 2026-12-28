# Relatorio de Evolucao do Projeto - AlertaAbrigo

**Projeto:** AlertaAbrigo - Plataforma de Gestao de Crises e Abrigos de Emergencia  
**Autora:** Erica Leandra Da Silva  
**Pasta:** `c:\Users\julio\Desktop\dio\alerta-abrigo`  
**Repositorio GitHub:** `https://github.com/cursoericaleandradasilva-max/alerta--abrigo.git`  
**Padrao adotado:** Clean Architecture (Hexagonal) + SOLID + Squad Multiagentes (`erica-java-agent`)

---

## Registro de Alteracoes

### 28/12/2026 - Fundacao do Projeto (Versao 1.0.0)

- **Solicitacao / Motivo:** criar um novo projeto independente de utilidade publica (separado do `conserta-ai`), estruturado desde o inicio com SOLID e seguindo o squad multiagentes (`Orquestrador`, `Executor`, `Examinador`, `Auditor`) e as skills (`clean-arch-scaffolder`, `tdd-test-suite-crafter`, `java-architect-review`) definidas em `erica-java-agent`.
- **O que foi criado:**
  - Configuracao base: `pom.xml` (Java 21, Spring Boot 3.3.3, Web, Actuator, Validation, Data JPA, H2, PostgreSQL, SpringDoc OpenAPI), `application.properties` (porta padrao `8082`, H2 persistente `./data/alertaabrigodb`, Virtual Threads) e `.gitignore` (com `/out/` na raiz para nao bloquear `adapter/out/`).
  - Camada `domain` (100% Java puro): `TipoAlerta`, `NivelGravidade`, `StatusAlerta` (sealed interface + records = State Pattern), `Alerta`, `Abrigo`, `RecursoNaoEncontradoException` e portas `AlertaRepositoryPort`, `AbrigoRepositoryPort`, `NotificadorEmergenciaPort`.
  - Camada `application` (100% Java puro): `EmitirAlertaUseCase`, `AtualizarStatusAlertaUseCase`, `ConsultarAlertasUseCase`, `CadastrarAbrigoUseCase`, `AlocarVagasAbrigoUseCase` e `ConsultarAbrigosUseCase`.
  - Camada `infrastructure`: entidades JPA, repositorios Spring Data, mappers, adaptadores (`AlertaRepositoryAdapter`, `AbrigoRepositoryAdapter`, `ConsoleNotificadorEmergenciaAdapter`), controllers RESTful (`/api/v1/alertas` e `/api/v1/abrigos`) com DTOs `record`, `GlobalExceptionHandler` seguindo RFC 7807 (`ProblemDetail`), `DomainConfig`, `OpenApiConfig` e `DatabaseSeeder` (2 alertas e 2 abrigos iniciais).
  - Testes automatizados (`Examinador`): `AlertaTest`, `AbrigoTest`, `EmitirAlertaUseCaseTest` e `AlocarVagasAbrigoUseCaseTest`.
- **Melhorias e garantias arquiteturais (Auditoria `java-architect-review`):**
  - Status do parecer: **APROVADO**.
  - Pureza do nucleo: `0` referencias a `org.springframework` em `domain/` e `application/`.
  - Injecao de dependencia: `0` usos de `@Autowired` em atributos (100% por construtor).
  - Seguranca de borda: nenhuma entidade JPA exposta nos controllers (apenas `record` DTOs), Bean Validation ativo e erros padronizados com `ProblemDetail` (RFC 7807).
  - Codigo limpo: zero emojis em codigo, testes e documentacao.
  - Verificacao automatizada: `mvn test -o` executado com `10` testes aprovados (`0` falhas, `0` erros, `0` ignorados).

### 28/12/2026 - Criacao da Interface Web HTML, CSS e JavaScript (Versao 1.1.0)

- **Solicitacao / Motivo:** oferecer uma interface web amigavel e responsiva integrada a API REST do AlertaAbrigo, utilizando HTML, CSS e JavaScript puros.
- **O que foi criado:**
  - `src/main/resources/static/index.html`: painel de KPIs (`Alertas Ativos`, `Gravidade Critica`, `Abrigos Abertos`, `Vagas Disponiveis`), formularios para emissao de alertas e cadastro de abrigos, tabelas filtraveis, modal reutilizavel de acoes e links para Swagger e Console H2.
  - `src/main/resources/static/css/style.css`: layout responsivo com contraste alto, barras de ocupacao de vagas, badges de gravidade/status e notificacoes toast.
  - `src/main/resources/static/js/app.js`: integracao completa com `/api/v1/alertas` e `/api/v1/abrigos` (GET, POST e PATCH), filtros em tempo real, leitura de erros RFC 7807 (`ProblemDetail`) e sanitizacao `escapeHtml` contra XSS.
- **Melhorias e evolucao:**
  - Permite operacao visual completa do ciclo de vida de alertas (`Ativo -> EmAtendimento -> Encerrado`) e alocacao/liberacao de vagas em abrigos diretamente pelo navegador.
  - Zero emojis na interface e no codigo, mantendo o padrao visual e tecnico do projeto.

### 28/12/2026 - Publicacao no GitHub (Branch `main`)

- **Solicitacao / Motivo:** versionar o projeto `alerta-abrigo` e publica-lo no repositorio remoto `https://github.com/cursoericaleandradasilva-max/alerta--abrigo.git`.
- **O que foi feito:** inicializacao do Git local, commit inicial com backend, testes, interface web e documentacao, e `git push -u origin main`.
- **Melhorias e evolucao:** codigo versionado, rastreavel e pronto para portifolio e deploy em nuvem.

### 28/12/2026 - Containerizacao Docker, PostgreSQL 16 e Configuracao de Deploy (Versao 1.2.0)

- **Solicitacao / Motivo:** preparar o projeto para execucao reproduzivel em qualquer ambiente e deploy em nuvem com banco de dados de producao.
- **O que foi adicionado / atualizado:**
  - `Dockerfile`: build multi-estagio (Maven + Java 21 JDK na compilacao, JRE 21 Alpine enxuta na execucao) expondo a porta `8082`.
  - `docker-compose.yml`: orquestracao da aplicacao junto ao **PostgreSQL 16** com `healthcheck`, volume persistente e desabilitacao automatica do console H2 (`H2_CONSOLE_ENABLED=false`).
  - `railway.toml`: configuracao de deploy com healthcheck em `/actuator/health` e politica de reinicio `ON_FAILURE`.
  - `README.md`: instrucoes de execucao local (H2), via Docker Compose (PostgreSQL 16) e em nuvem (Railway).
- **Melhorias e evolucao:** paridade entre desenvolvimento e producao, isolamento de ambiente via containers, persistencia robusta com PostgreSQL 16 e deploy automatizado pronto para nuvem.

### 28/12/2026 - Correcao Ortografica e Acentuacao na Interface Web (Versao 1.2.1)

- **Solicitacao / Motivo:** revisao linguistica solicitada para corrigir palavras sem acentuacao e melhorar a legibilidade dos rotulos exibidos na pagina web (`index.html` e `app.js`).
- **O que foi alterado:**
  - `src/main/resources/static/index.html`: revisao e acentuacao de todos os titulos, labels, placeholders, opcoes de filtro, botoes e rodape (`Gestão`, `Emergência`, `Crítica`, `Disponíveis`, `Região`, `Descrição`, `Ações`, `Endereço`, `Ocupação`, `Ação`, `Incêndio`, `Emergência Sanitária`).
  - `src/main/resources/static/js/app.js`: adicionados mapas de exibicao amigavel (`LABELS_TIPO`, `LABELS_GRAVIDADE`, `LABELS_STATUS`) para exibir `Em Atendimento`, `Crítica`, `Incêndio`, `Emergência Sanitária` etc. com acentuacao correta, mantendo os valores originais da API intactos; acentuacao aplicada em mensagens de modal e toast (`Equipe Responsável`, `Resolução`, `Situação normalizada`, `Concluído`, `operação`, `comunicação`).
- **Melhorias e evolucao:** interface web mais clara, natural e profissional em portugues do Brasil, preservando total compatibilidade com os contratos REST e o filtro em tempo real.
