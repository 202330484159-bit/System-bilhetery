# Roteiro de apresentação do TCC — CineTickets

> **Documento de apoio para apresentação e redação do TCC.** Elaborado a partir da leitura do código disponível na branch `main` do repositório em 1º dez. 2026. Adapte os campos entre colchetes e confirme o modelo exigido pela instituição e pelo orientador antes da entrega final.

## 1. Identificação do projeto

- **Título sugerido:** CineTickets: desenvolvimento de um sistema web demonstrativo de bilheteria de cinema.
- **Área:** Desenvolvimento de Sistemas / Engenharia de Software.
- **Autores:** [nomes dos integrantes].
- **Instituição:** [nome da instituição].
- **Orientador(a):** [nome].
- **Local e ano:** [cidade], 2026.

## 2. Resumo do projeto

O CineTickets é um sistema web demonstrativo desenvolvido para apresentar um fluxo de consulta de filmes e uma área administrativa para gerenciamento do catálogo. A solução é dividida em frontend, backend e banco de dados. O frontend foi construído com HTML, CSS e JavaScript. O backend utiliza Java 21 e Spring Boot para disponibilizar uma API REST. A persistência é feita em PostgreSQL, hospedado no Supabase. O acesso administrativo é protegido por Spring Security e JSON Web Token (JWT).

O catálogo público consulta os filmes ativos na API. O administrador autenticado pode cadastrar, editar e desativar filmes. A aplicação também apresenta telas de seleção de assentos, checkout e consulta de ingressos, mas esses passos são protótipos demonstrativos que armazenam dados no navegador: não criam reservas reais, não bloqueiam assentos entre usuários e não processam pagamentos.

**Palavras-chave:** sistema web; bilheteria; API REST; Java; Spring Boot; JWT; PostgreSQL.

## 3. Roteiro oral sugerido (8 a 10 minutos)

### 3.1 Abertura e apresentação (aprox. 40 segundos)

“Bom dia/boa tarde. Nosso projeto é o CineTickets, um sistema web demonstrativo de bilheteria de cinema. A proposta foi desenvolver uma aplicação que reúna um catálogo de filmes e uma área administrativa protegida, utilizando tecnologias atuais de desenvolvimento web e backend. Durante a apresentação, vamos mostrar a arquitetura, as ferramentas, o funcionamento da API, a segurança com JWT e os conceitos de orientação a objetos aplicados no código.”

### 3.2 Problema e objetivo (aprox. 1 minuto)

“Em um processo de bilheteria, informações sobre filmes precisam ser consultadas e atualizadas de forma organizada. O objetivo do CineTickets foi criar uma aplicação que demonstrasse esse fluxo: o visitante consulta os filmes disponíveis, enquanto um administrador autenticado pode manter o catálogo atualizado. Também desenvolvemos telas que simulam a jornada de escolha de assentos e visualização de ingressos, deixando explícito que essa parte ainda não representa uma venda real.”

**Objetivo geral sugerido:** desenvolver um sistema web demonstrativo de bilheteria de cinema, com catálogo integrado a uma API REST e gerenciamento administrativo protegido por autenticação.

**Objetivos específicos:**
- construir uma interface web responsiva para consulta do catálogo;
- desenvolver uma API REST para operações de filmes;
- persistir filmes e usuários em banco de dados relacional;
- proteger operações administrativas com autenticação e autorização;
- validar os dados recebidos pela API;
- automatizar verificações de qualidade do código;
- documentar limitações e possibilidades de evolução.

### 3.3 Arquitetura geral (aprox. 1 minuto)

“A aplicação foi separada em três partes principais. O frontend é a interface utilizada no navegador. O backend recebe as requisições, aplica as regras de negócio, valida os dados e controla o acesso. O banco de dados armazena os filmes e os usuários administrativos. A comunicação entre frontend e backend acontece por HTTP, usando JSON como formato de troca de dados.”

Fluxo simplificado:

```text
Navegador
  |
  | HTML, CSS e JavaScript
  | requisições HTTP / JSON
  v
API REST — Java 21 / Spring Boot
  | autenticação, autorização e regras
  v
PostgreSQL — Supabase
```

Hospedagem e apoio ao desenvolvimento:
- **Vercel:** publicação do frontend estático.
- **Render:** hospedagem configurada para a API backend por meio de Docker.
- **Supabase:** serviço gerenciado que disponibiliza o PostgreSQL.
- **GitHub:** repositório, histórico de versões e automação de testes.
- **GitHub Codespaces:** ambiente de desenvolvimento em nuvem utilizado no fluxo de trabalho.

### 3.4 Demonstração do sistema (aprox. 2 minutos)

Ordem sugerida:
1. Abrir a página inicial e mostrar o catálogo público.
2. Demonstrar a busca/filtro de filmes, se houver registros disponíveis.
3. Abrir a área administrativa e mostrar que, antes da autenticação, os controles administrativos ficam ocultos.
4. Fazer login com a conta de demonstração, sem exibir credenciais no projetor.
5. Cadastrar ou editar um filme de teste.
6. Voltar ao catálogo e mostrar que a informação vem da API.
7. Desativar o filme de teste, explicando que o registro é preservado no banco e deixa de aparecer na listagem pública.

**Atenção durante a demonstração:** não exibir senhas, tokens JWT, URLs JDBC com credenciais ou valores de variáveis secretas. Se o serviço demorar para iniciar, explique que o backend está hospedado em uma camada gratuita e pode apresentar atraso de inicialização.

### 3.5 Backend, API e endpoints (aprox. 1 minuto)

“API significa Interface de Programação de Aplicações. Ela define como sistemas diferentes trocam informações. No CineTickets, o frontend envia requisições HTTP para endpoints da API. Endpoint é o endereço de uma operação disponibilizada pelo servidor, normalmente combinado com um método HTTP.”

| Método | Endpoint | Finalidade | Acesso |
|---|---|---|---|
| POST | `/api/auth/login` | autenticar administrador e receber token | público |
| GET | `/api/filmes` | listar filmes ativos | público |
| GET | `/api/filmes/{id}` | consultar filme ativo pelo identificador | público |
| GET | `/api/filmes?todos=true` | listar também filmes inativos | ADMIN |
| POST | `/api/filmes` | cadastrar filme | ADMIN |
| PUT | `/api/filmes/{id}` | atualizar filme | ADMIN |
| DELETE | `/api/filmes/{id}` | desativar filme (exclusão lógica) | ADMIN |

Métodos HTTP mais relevantes:
- **GET:** consulta dados.
- **POST:** envia dados para criação ou processamento.
- **PUT:** atualiza um recurso existente.
- **DELETE:** solicita a remoção lógica do recurso neste projeto.

Códigos HTTP que podem aparecer:
- **200:** requisição concluída com sucesso.
- **201:** recurso criado.
- **204:** operação concluída sem corpo de resposta.
- **400:** dados enviados inválidos.
- **401:** autenticação ausente ou inválida.
- **403:** usuário autenticado, mas sem permissão para a operação.
- **404:** recurso não encontrado.

### 3.6 JSON: o formato de comunicação (aprox. 40 segundos)

“JSON é a sigla de JavaScript Object Notation. É um formato textual leve para representar e transportar dados estruturados. Ele não é um banco de dados nem uma linguagem de programação. É um formato que permite que JavaScript e Java troquem informações de maneira padronizada (BRAY, 2017).”

Exemplo simplificado de dados enviados para cadastrar um filme:

```json
{
  "titulo": "Filme de exemplo",
  "genero": "Aventura",
  "duracaoMinutos": 110,
  "classificacaoIndicativa": "12 anos",
  "sinopse": "Sinopse demonstrativa.",
  "ativo": true
}
```

“Cada propriedade tem um nome e um valor. O backend recebe esse JSON, converte os campos para um objeto de requisição, valida os dados e encaminha a operação para a camada de serviço.”

### 3.7 Autenticação, JWT e segurança (aprox. 1 minuto)

“JWT significa JSON Web Token. É um formato compacto de token que transporta declarações, chamadas claims, e pode ser assinado para que o servidor verifique sua integridade (JONES; BRADLEY; SAKIMURA, 2015). No CineTickets, o JWT é usado para identificar a sessão administrativa nas requisições protegidas.”

Fluxo implementado:
1. O administrador envia e-mail e senha para `POST /api/auth/login`.
2. O backend procura o usuário e compara a senha informada com o hash armazenado usando BCrypt.
3. Se os dados estiverem corretos e o usuário estiver ativo, o backend gera um JWT assinado.
4. O frontend guarda o token em `sessionStorage` durante a sessão da aba.
5. Nas requisições administrativas, o frontend envia o cabeçalho `Authorization: Bearer <token>`.
6. O filtro JWT valida a assinatura e a validade temporal do token. O backend também consulta o usuário no banco e verifica se continua ativo e com perfil ADMIN.
7. O Spring Security permite ou bloqueia a operação de acordo com as regras configuradas.

**JWT não é a senha do usuário e não deve ser tratado como criptografia do conteúdo.** No formato assinado usado pelo projeto, o token protege a integridade e permite verificar a origem; os dados do payload não devem conter segredos. O segredo de assinatura fica em variável de ambiente e não no repositório.

Outras medidas implementadas:
- **BCrypt:** algoritmo de hash de senha com fator de custo configurado em 12; o sistema compara a senha com o hash, sem armazenar a senha em texto puro.
- **Spring Security:** define quais rotas são públicas e quais exigem o perfil ADMIN.
- **Validação de entrada:** anotações como `@NotBlank`, `@Size`, `@Min` e `@Max` limitam e verificam os dados recebidos.
- **CORS:** restringe quais origens de frontend podem fazer requisições ao backend no navegador.
- **HTTPS:** deve ser utilizado na comunicação publicada para proteger os dados em trânsito.
- **Segredos por ambiente:** `DB_URL`, `JWT_SECRET`, `ADMIN_EMAIL` e `ADMIN_PASSWORD` são configurações externas, não valores para publicar no código.

**Limitação de segurança a explicar com transparência:** o token está em `sessionStorage`. Isso reduz sua persistência após o encerramento da sessão da aba, mas não o protege de código JavaScript malicioso executado na mesma origem. O próprio README do frontend recomenda avaliar cookies `HttpOnly`, `Secure` e `SameSite` em uma evolução de produção. Também não há revogação antecipada geral de JWT; a verificação de usuário ativo no banco permite bloquear contas desativadas.

### 3.8 Banco de dados e persistência (aprox. 50 segundos)

“O banco de dados utilizado é PostgreSQL, um sistema gerenciador de banco de dados relacional. O projeto utiliza o Supabase como serviço gerenciado para hospedar essa instância. Os dados são organizados em tabelas, com colunas, tipos e restrições.”

Tabelas criadas pelas migrações:
- **filmes:** identificador UUID, título, gênero, duração, classificação indicativa, sinopse, situação ativa e data de criação.
- **usuarios:** identificador UUID, e-mail único, hash da senha, perfil e situação ativa.

Ferramentas relacionadas:
- **Spring Data JPA:** simplifica o acesso aos dados por meio de repositórios Java.
- **Hibernate:** implementação de ORM utilizada pelo JPA para relacionar objetos Java às tabelas relacionais.
- **JDBC Driver PostgreSQL:** permite que a aplicação Java se conecte ao PostgreSQL.
- **Flyway:** controla alterações do esquema por migrações SQL versionadas, como `V1__create_filmes.sql` e `V2__create_usuarios.sql`.
- **UUID:** identificador único utilizado como chave primária dos registros.
- **`ddl-auto: validate`:** o Hibernate confere se o mapeamento corresponde ao esquema, sem criar ou alterar tabelas automaticamente.

A exclusão de filme é lógica: o endpoint DELETE altera o campo `ativo` para falso. O registro permanece armazenado e deixa de aparecer na listagem pública.

### 3.9 Orientação a objetos: herança e polimorfismo (aprox. 1 minuto)

“Herança é um mecanismo da programação orientada a objetos em que uma classe deriva de outra, reaproveitando comportamentos e podendo especializá-los. Polimorfismo permite que uma referência de um tipo mais geral seja utilizada com implementações específicas, e que métodos sobrescritos sejam executados de acordo com o tipo real do objeto.”

**Exemplo real de herança no CineTickets:**

No arquivo `JwtAuthenticationFilter.java`, a classe é declarada assim:

```java
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(...) {
        // valida o token e continua a cadeia de filtros
    }
}
```

A classe `JwtAuthenticationFilter` herda de `OncePerRequestFilter`, fornecida pelo Spring. Assim, especializa um filtro que é executado uma vez por requisição. A anotação `@Override` indica que o método `doFilterInternal` está sobrescrevendo um método definido na classe-pai.

**Exemplo de polimorfismo relacionado ao mesmo trecho:**

O Spring trabalha com a abstração do filtro e executa a implementação concreta registrada na cadeia de segurança. O comportamento específico de `JwtAuthenticationFilter` é utilizado no contexto geral de filtros. Isso ilustra polimorfismo por sobrescrita: uma implementação especializada responde à chamada definida pela abstração.

**Outro exemplo real de herança por interface:**

```java
public interface FilmeRepository extends JpaRepository<Filme, UUID> {
    List<Filme> findAllByAtivoTrueOrderByTituloAsc();
}
```

`FilmeRepository` estende a interface `JpaRepository`, herdando operações de persistência, como salvar, procurar e excluir. O Spring Data JPA fornece em tempo de execução uma implementação/proxy dessa interface. O código da aplicação programa contra a interface, não contra uma classe concreta específica.

**Cuidado conceitual para a banca:** não afirmar que a entidade `Filme` herda de uma classe de negócio chamada “Produto” ou “Ingresso”; isso não existe no código atual. Os exemplos demonstráveis de herança são a extensão de `OncePerRequestFilter` e de `JpaRepository`. A sobrescrita de `doFilterInternal` é o exemplo mais direto para explicar polimorfismo. O projeto utiliza orientação a objetos, mas não possui uma hierarquia própria de entidades de domínio com subclasses.

### 3.10 Docker, Dockerfile e implantação (aprox. 50 segundos)

“Docker é uma plataforma de empacotamento e execução de aplicações em containers. Um container reúne a aplicação e os componentes necessários para executá-la em um ambiente previsível. O Dockerfile é um arquivo de instruções para construir a imagem do container.”

O `backend/Dockerfile` usa duas etapas:
1. **Etapa de build:** imagem Maven com Eclipse Temurin 21, copia o projeto e executa `mvn -DskipTests package`, produzindo o arquivo JAR.
2. **Etapa de execução:** imagem menor com Java 21 JRE, copia somente o JAR gerado e inicia a API.

Essa estratégia é chamada de *multi-stage build*: a imagem final não precisa carregar todas as ferramentas utilizadas na compilação (DOCKER, [s. d.]).

**Diferença entre os arquivos:**
- **Dockerfile:** descreve como construir a imagem da aplicação backend.
- **docker-compose.yml:** descreve serviços locais que podem ser iniciados em conjunto. No projeto, configura um PostgreSQL 16 local com volume persistente e verificação de saúde.
- **render.yaml:** descreve parte da configuração de implantação do serviço backend no Render, incluindo Dockerfile, região, variáveis de ambiente e verificação de saúde.

O Docker Compose é uma opção para desenvolvimento local; o backend publicado pode conectar-se ao PostgreSQL gerenciado no Supabase.

### 3.11 Testes e qualidade (aprox. 40 segundos)

“Os testes automatizados verificam comportamentos importantes sem depender de uma demonstração manual a cada alteração.”

Ferramentas:
- **JUnit 5:** estrutura de testes usada pelo ecossistema Spring Boot.
- **Spring Boot Test e MockMvc:** permitem iniciar o contexto de teste e simular requisições HTTP.
- **Spring Security Test:** apoia testes relacionados à segurança.
- **H2:** banco de dados em memória usado no perfil de testes, isolando os testes do banco remoto.
- **Maven:** gerencia dependências, compilação e execução de testes.
- **GitHub Actions:** executa automaticamente a verificação do backend com `mvn verify` e a checagem sintática dos arquivos JavaScript.
- **Dependabot:** verifica atualizações de dependências Maven e GitHub Actions e pode abrir solicitações de atualização.

Os testes de integração cobrem, entre outros casos: catálogo público, bloqueio de cadastro sem token, token inválido, login, criação de filme por administrador, usuário desativado, dados inválidos e consulta de filmes inativos sem permissão.

### 3.12 Limitações e trabalhos futuros (aprox. 40 segundos)

“É importante distinguir o que está integrado do que ainda é uma simulação. Atualmente, o catálogo e a administração de filmes estão integrados ao backend e ao banco. Já seleção de assentos, checkout e ingressos são demonstrativos e utilizam armazenamento local do navegador.”

Evoluções possíveis:
- criar entidades e endpoints para salas, sessões, assentos, reservas e ingressos;
- implementar controle transacional de assentos para impedir reservas simultâneas;
- integrar um provedor de pagamento em ambiente apropriado;
- implementar cadastro de clientes e recuperação de senha;
- evoluir a gestão de sessões e disponibilidade;
- avaliar cookies seguros para armazenamento de sessão;
- ampliar testes de integração com PostgreSQL real e testes de interface.

### 3.13 Encerramento (aprox. 20 segundos)

“Concluímos que o CineTickets demonstra a integração entre interface web, API REST, persistência relacional e autenticação administrativa. O desenvolvimento também permitiu aplicar conceitos de orientação a objetos, segurança, validação, testes e implantação. Como próximos passos, o sistema pode evoluir para uma solução de bilheteria com reservas persistentes e pagamentos integrados. Obrigado.”

## 4. Glossário técnico para perguntas da banca

| Termo | Explicação curta | Exemplo no CineTickets |
|---|---|---|
| API | Interface que permite a comunicação entre sistemas. | Frontend consulta `/api/filmes`. |
| API REST | API organizada em recursos e métodos HTTP. | Recurso `/api/filmes` com GET, POST, PUT e DELETE. |
| Endpoint | Rota específica disponibilizada pela API. | `POST /api/auth/login`. |
| HTTP | Protocolo de comunicação usado na web. | Requisições do navegador ao backend. |
| JSON | Formato textual para troca de dados estruturados. | Corpo enviado ao cadastrar um filme. |
| Backend | Parte responsável por regras, processamento e persistência. | Aplicação Java/Spring Boot. |
| Frontend | Parte visual e interativa executada no navegador. | HTML, CSS e JavaScript em `web/`. |
| Framework | Conjunto de ferramentas e convenções que facilita o desenvolvimento. | Spring Boot. |
| Biblioteca | Código reutilizável chamado pela aplicação. | JJWT para criação e validação de JWT. |
| ORM | Mapeia objetos da aplicação para tabelas relacionais. | Hibernate/JPA. |
| Repository | Abstração para operações de persistência. | `FilmeRepository`. |
| DTO | Objeto usado para transportar dados entre camadas. | `FilmeRequest` e `FilmeResponse`. |
| JWT | Token assinado que carrega declarações sobre o usuário. | Token emitido no login administrativo. |
| Claim | Informação contida no payload de um JWT. | E-mail como subject e perfil como claim. |
| Hash de senha | Representação derivada da senha para verificação sem guardar o texto original. | BCrypt em `senha_hash`. |
| BCrypt | Algoritmo de hash de senha com custo configurável. | `BCryptPasswordEncoder(12)`. |
| CORS | Política que controla origens autorizadas a chamar a API pelo navegador. | `CORS_ALLOWED_ORIGINS`. |
| Validação | Verificação de formato e limites dos dados recebidos. | Duração entre 1 e 600 minutos. |
| Migração | Alteração versionada do esquema do banco. | Scripts SQL V1 e V2 do Flyway. |
| Docker | Plataforma para construir e executar containers. | Container da API. |
| Dockerfile | Instruções de construção de uma imagem. | `backend/Dockerfile`. |
| Docker Compose | Configuração de serviços que podem ser executados juntos. | PostgreSQL local. |
| JAR | Arquivo Java empacotado para execução. | `cinetickets-api-0.1.0-SNAPSHOT.jar`. |
| CI | Integração contínua: verificações automáticas em alterações. | Workflow do GitHub Actions. |
| Herança | Classe ou interface deriva de outra, reutilizando contrato/comportamento. | `JwtAuthenticationFilter extends OncePerRequestFilter`. |
| Polimorfismo | Uma abstração pode representar diferentes implementações. | Sobrescrita de `doFilterInternal` no filtro do Spring. |
| Exclusão lógica | Registro é marcado como inativo em vez de removido fisicamente. | DELETE de filme muda `ativo` para falso. |
| UUID | Identificador único de 128 bits. | Chave primária de filmes e usuários. |
| sessionStorage | Armazenamento do navegador associado à sessão da aba. | Token administrativo. |
| localStorage | Armazenamento persistente no navegador. | Pedido e ingressos demonstrativos. |

## 5. Estrutura de pastas do repositório

```text
System-bilhetery/
├── .github/
│   ├── workflows/backend-ci.yml     # automação de build e testes
│   └── dependabot.yml               # atualizações de dependências
├── backend/
│   ├── Dockerfile                   # imagem da API
│   ├── docker-compose.yml           # PostgreSQL local
│   ├── pom.xml                      # dependências e build Maven
│   └── src/
│       ├── main/java/br/com/cinetickets/
│       │   ├── auth/                # login e serviço de autenticação
│       │   ├── config/              # JWT e configuração de segurança
│       │   ├── filme/               # entidade, controller, service e repository
│       │   ├── usuario/             # entidade e repository de usuário
│       │   └── shared/              # tratamento compartilhado de exceções
│       ├── main/resources/
│       │   ├── application.yml      # configuração por ambiente
│       │   └── db/migration/        # scripts Flyway
│       └── test/                    # testes automatizados
├── web/
│   ├── admin/                       # painel administrativo
│   ├── css/                         # estilos
│   ├── js/                          # lógica do frontend
│   ├── pages/                       # assentos, checkout e ingressos
│   └── index.html                   # catálogo
├── render.yaml                      # configuração de deploy Render
├── Cinema.java                      # protótipo legado independente em Swing
└── README.md
```

**Observação sobre `Cinema.java`:** o arquivo contém um protótipo Java Swing independente, com interface desktop e simulação de assentos VIP/normal. Ele não é o backend Spring Boot nem integra o fluxo web atual. Na apresentação, cite-o como protótipo inicial/legado somente se isso fizer parte da história real do desenvolvimento.

## 6. Orientação para adequação às normas ABNT

A normalização final deve seguir o manual da instituição, caso exista, e as edições vigentes das normas aplicáveis. Como referência geral, consultar:
- **ABNT NBR 14724:2024 (versão corrigida em 2025):** apresentação de trabalhos acadêmicos.
- **ABNT NBR 10520:2023:** citações em documentos.
- **ABNT NBR 6023:2025:** elaboração de referências.
- **ABNT NBR 6024:2012:** numeração progressiva das seções.
- **ABNT NBR 6027:2012:** apresentação do sumário.
- **ABNT NBR 6028:2021:** resumo, resenha e recensão.

Checklist de preparação:
- [ ] usar o modelo e as regras específicas da instituição;
- [ ] organizar o trabalho em elementos pré-textuais, textuais e pós-textuais conforme a modalidade exigida;
- [ ] numerar seções progressivamente e manter hierarquia consistente;
- [ ] inserir citações indiretas no sistema autor-data e listar todas as fontes citadas nas referências;
- [ ] identificar e numerar figuras, diagramas e tabelas, com título e fonte;
- [ ] incluir referências de documentação técnica, normas, RFCs e repositório;
- [ ] revisar ortografia, siglas na primeira ocorrência e consistência dos termos;
- [ ] não incluir senhas, tokens, chaves, URLs JDBC com credenciais ou outros segredos em capturas de tela e anexos.

**Importante:** este roteiro não substitui a leitura das normas nem o template da instituição. A instituição pode estabelecer detalhes adicionais ou um modelo próprio.

## 7. Perguntas prováveis da banca e respostas sugeridas

**Por que utilizar uma API?**  
Para separar a interface das regras e dos dados. Assim, diferentes clientes podem consumir os mesmos serviços, e o backend centraliza validação, segurança e persistência.

**Por que utilizar JWT?**  
Para que o backend reconheça o administrador nas requisições protegidas sem manter uma sessão HTTP tradicional no servidor. O token é assinado, possui validade e é verificado pelo filtro de segurança.

**JWT é criptografado?**  
Não necessariamente. No projeto, ele é assinado para verificar integridade e autenticidade. O payload não deve conter senhas ou informações secretas.

**Qual a diferença entre autenticação e autorização?**  
Autenticação verifica quem está acessando. Autorização verifica o que esse usuário pode fazer. No CineTickets, o login autentica e o perfil ADMIN autoriza operações de gerenciamento.

**Por que BCrypt?**  
Porque senhas não devem ser armazenadas em texto puro. BCrypt produz um hash próprio para armazenamento e permite comparar a senha informada com o hash.

**Por que usar Flyway?**  
Para versionar as alterações no banco por scripts SQL ordenados, facilitando a evolução do esquema de forma controlada.

**O que o Dockerfile faz?**  
Define como construir a imagem que contém o backend empacotado. No projeto, uma etapa compila com Maven e outra executa o JAR com Java 21 JRE.

**O que é JSON?**  
É um formato textual padronizado para representar dados estruturados e permitir a comunicação entre frontend e backend.

**O sistema vende ingressos de verdade?**  
Não nesta versão. O catálogo e a administração de filmes estão integrados. Assentos, checkout e ingressos são demonstrativos, armazenados no navegador, sem reserva persistente ou pagamento real.

**Onde aparecem herança e polimorfismo?**  
A classe `JwtAuthenticationFilter` herda de `OncePerRequestFilter` e sobrescreve `doFilterInternal`. Isso demonstra herança e polimorfismo por sobrescrita. A interface `FilmeRepository` também estende `JpaRepository`, herdando seu contrato de operações de persistência.

**Por que usar H2 nos testes e PostgreSQL na aplicação?**  
H2 em memória permite testes isolados e rápidos, sem depender do banco remoto. O ambiente principal usa PostgreSQL, que é o banco relacional configurado para persistência.

## 8. Referências

ASSOCIAÇÃO BRASILEIRA DE NORMAS TÉCNICAS. **ABNT NBR 14724:2024: informação e documentação — trabalhos acadêmicos — apresentação**. Rio de Janeiro: ABNT, 2024. Versão corrigida em 2025.

ASSOCIAÇÃO BRASILEIRA DE NORMAS TÉCNICAS. **ABNT NBR 10520:2023: informação e documentação — citações em documentos — apresentação**. Rio de Janeiro: ABNT, 2023.

ASSOCIAÇÃO BRASILEIRA DE NORMAS TÉCNICAS. **ABNT NBR 6023:2025: informação e documentação — referências — elaboração**. Rio de Janeiro: ABNT, 2025.

BRAY, Tim (ed.). **The JavaScript Object Notation (JSON) Data Interchange Format**. RFC 8259. Internet Engineering Task Force, dez. 2017. Disponível em: https://www.rfc-editor.org/rfc/rfc8259. Acesso em: 1 dez. 2026.

DOCKER. **Multi-stage builds**. Docker Documentation, [s. d.]. Disponível em: https://docs.docker.com/build/building/multi-stage/. Acesso em: 1 dez. 2026.

JONES, Michael; BRADLEY, John; SAKIMURA, Nat. **JSON Web Token (JWT)**. RFC 7519. Internet Engineering Task Force, maio 2015. Disponível em: https://www.rfc-editor.org/rfc/rfc7519. Acesso em: 1 dez. 2026.

JONES, Michael; BRADLEY, John; SAKIMURA, Nat. **JSON Web Token Best Current Practices**. RFC 8725. Internet Engineering Task Force, fev. 2020. Disponível em: https://www.rfc-editor.org/rfc/rfc8725. Acesso em: 1 dez. 2026.

202330484159-BIT. **System-bilhetery: CineTickets**. GitHub, 2026. Repositório de código-fonte. Disponível em: https://github.com/202330484159-bit/System-bilhetery. Acesso em: 1 dez. 2026.

SPRING. **Spring Boot Reference Documentation**. [s. d.]. Disponível em: https://docs.spring.io/spring-boot/reference/. Acesso em: 1 dez. 2026.

SPRING. **Spring Security Reference**. [s. d.]. Disponível em: https://docs.spring.io/spring-security/reference/. Acesso em: 1 dez. 2026.

SPRING. **Spring Data JPA Reference Documentation**. [s. d.]. Disponível em: https://docs.spring.io/spring-data/jpa/reference/. Acesso em: 1 dez. 2026.

APACHE SOFTWARE FOUNDATION. **Maven Documentation**. [s. d.]. Disponível em: https://maven.apache.org/guides/. Acesso em: 1 dez. 2026.

POSTGRESQL GLOBAL DEVELOPMENT GROUP. **PostgreSQL Documentation**. [s. d.]. Disponível em: https://www.postgresql.org/docs/. Acesso em: 1 dez. 2026.

REDGATE. **Flyway Documentation**. [s. d.]. Disponível em: https://documentation.red-gate.com/flyway. Acesso em: 1 dez. 2026.

GITHUB. **GitHub Actions Documentation**. [s. d.]. Disponível em: https://docs.github.com/en/actions. Acesso em: 1 dez. 2026.

VERCEL. **Documentation**. [s. d.]. Disponível em: https://vercel.com/docs. Acesso em: 1 dez. 2026.

RENDER. **Documentation**. [s. d.]. Disponível em: https://render.com/docs. Acesso em: 1 dez. 2026.

SUPABASE. **Supabase Documentation**. [s. d.]. Disponível em: https://supabase.com/docs. Acesso em: 1 dez. 2026.

---

## 9. Conferência técnica antes da apresentação

- [ ] Confirmar que o site de produção abre e que o catálogo carrega.
- [ ] Confirmar que a API está respondendo.
- [ ] Testar login administrativo antes da banca.
- [ ] Testar cadastro/edição/desativação com um filme de demonstração e depois limpar o registro de teste, se necessário.
- [ ] Não depender de conexão de internet sem ter um plano alternativo de capturas de tela.
- [ ] Preparar imagens sem dados pessoais, credenciais ou tokens.
- [ ] Repetir a explicação das limitações: sem reservas reais, sem bloqueio concorrente de assentos e sem pagamento real.
- [ ] Confirmar com o orientador o tempo de apresentação e as exigências de formatação da instituição.


---

## 17. Atualização técnica — envio de cartazes e banners

> Esta seção documenta a implementação da funcionalidade de imagens do catálogo. O frontend e a documentação foram integrados à `main` pela PR #15; a parte backend foi replicada e integrada à branch `feature/autenticacao-jwt-admin`, acompanhada pelo serviço Render, pela PR #16. A PR #15 passou no workflow Backend CI, incluindo `mvn verify` e a checagem de sintaxe JavaScript. A publicação do backend deve ser considerada concluída somente após confirmar o novo deploy Render e testar os endpoints no ambiente publicado.

### 17.1 Objetivo

Permitir que o administrador associe duas imagens a cada filme:
- **Cartaz:** imagem vertical apresentada na área principal do card do filme.
- **Banner:** imagem horizontal apresentada como faixa visual complementar no card do catálogo.

O recurso elimina a necessidade de manter as imagens apenas no navegador ou de utilizar símbolos e cores como representação definitiva dos cartazes.

### 17.2 Funcionamento no painel administrativo

No formulário de cadastro, o administrador pode selecionar um cartaz e um banner. O cadastro do filme é realizado primeiro pela API. Após a criação do registro e o recebimento do identificador UUID, o frontend envia cada arquivo separadamente ao backend.

Na edição de um filme, o administrador pode selecionar um novo arquivo para substituir o cartaz, o banner ou ambos. Quando um campo de imagem fica vazio, a imagem existente é mantida.

Formatos aceitos:
- JPEG/JPG;
- PNG;
- WebP.

Limite: 5 MB por arquivo.

### 17.3 Endpoints de imagem

| Método | Endpoint | Finalidade | Acesso |
|---|---|---|---|
| PUT | `/api/filmes/{id}/imagens/cartaz` | enviar ou substituir o cartaz | ADMIN |
| PUT | `/api/filmes/{id}/imagens/banner` | enviar ou substituir o banner | ADMIN |
| GET | `/api/filmes/{id}/imagens/cartaz` | disponibilizar o cartaz | público |
| GET | `/api/filmes/{id}/imagens/banner` | disponibilizar o banner | público |

Os endpoints PUT recebem o arquivo no formato `multipart/form-data`, no campo `arquivo`. O frontend utiliza a API Fetch e o objeto `FormData`; o navegador define automaticamente o boundary do multipart, por isso o código não deve forçar manualmente o cabeçalho `Content-Type: application/json` nesse tipo de requisição.

Os endpoints GET retornam os bytes da imagem com o respectivo tipo de mídia, como `image/jpeg`, `image/png` ou `image/webp`.

### 17.4 Persistência no PostgreSQL

As imagens são armazenadas no próprio banco PostgreSQL como dados binários no tipo `BYTEA`. A migration Flyway V3 cria a tabela `filme_imagens`, relacionada à tabela `filmes` por meio do identificador UUID do filme.

A tabela armazena:
- identificador UUID da imagem;
- identificador UUID do filme;
- tipo da imagem (`cartaz` ou `banner`);
- tipo de conteúdo MIME;
- tamanho em bytes;
- conteúdo binário;
- data e hora da última atualização.

Uma restrição de unicidade impede que um mesmo filme tenha mais de um registro para o mesmo tipo de imagem. O envio de uma nova imagem do mesmo tipo atualiza o arquivo existente.

A tabela `filmes` recebe os indicadores `tem_cartaz` e `tem_banner`. Esses campos permitem que o DTO retorne URLs apenas para imagens efetivamente cadastradas, evitando requisições desnecessárias para arquivos inexistentes.

### 17.5 Validação e segurança

O backend:
- exige autenticação e autorização ADMIN para envio ou substituição;
- limita o tamanho do arquivo a 5 MB;
- aceita somente os tipos MIME JPEG, PNG e WebP;
- verifica a assinatura binária inicial para reduzir o risco de arquivos que apenas declaram um MIME type de imagem;
- não utiliza o nome original do arquivo como caminho de armazenamento;
- disponibiliza leitura pública somente para as rotas específicas de imagem;
- mantém as demais operações da API protegidas pelas regras existentes.

A assinatura binária é uma validação de formato, não uma análise antivírus ou uma garantia absoluta de que o arquivo esteja livre de conteúdo malicioso. A aplicação também deve permanecer atrás de HTTPS em produção.

### 17.6 Integração com o catálogo

O DTO `FilmeResponse` passa a disponibilizar os campos:
- `cartazUrl`;
- `bannerUrl`.

O frontend converte os caminhos retornados em URLs completas utilizando o endereço configurado da API. O cartaz é exibido na área vertical do card e o banner na faixa horizontal complementar. Se um filme ainda não possuir imagem, o catálogo preserva o fallback visual já existente.

### 17.7 Testes automatizados e validação

A suíte de integração adiciona verificações para:
- envio autenticado de cartaz;
- leitura pública da imagem enviada;
- retorno da URL do cartaz no detalhe do filme;
- bloqueio de envio sem autenticação;
- rejeição de arquivo que não corresponda a um formato de imagem permitido.

O workflow Backend CI da PR #15 foi concluído com sucesso: `mvn -B -f backend/pom.xml verify`, `node --check web/js/app.js` e `node --check web/js/admin-auth.js`. A mesma implementação backend foi portada para a branch conectada ao Render pela PR #16. A validação final de publicação exige confirmar o deploy dessa branch e executar testes HTTP dos endpoints no serviço Render.

### 17.8 Limitação de armazenamento

Nesta implementação, os arquivos são armazenados como `BYTEA` no PostgreSQL. Essa estratégia mantém os arquivos persistentes e simplifica a implantação, pois utiliza a conexão já existente com o banco. Para catálogos muito grandes ou arquivos de alta resolução, uma evolução arquitetural possível é migrar os binários para um serviço de armazenamento de objetos, mantendo no PostgreSQL apenas os metadados e os caminhos dos arquivos.


---

## 18. Atualização de produção e roteiro final — 1º de dezembro de 2026

Esta seção atualiza o estado de implantação após a revisão de produção. Ela complementa as seções anteriores e deve prevalecer quando houver diferença entre uma observação antiga e o estado atual.

### 18.1 Estado das publicações

- **Frontend:** branch `main`, publicado na Vercel. A implantação de produção do commit `e0f5a4c` foi concluída com status READY.
- **Backend:** serviço Render `cinetickets-api-eqww`, conectado à branch `feature/autenticacao-jwt-admin`. A implantação do commit `7136d46` foi concluída com status LIVE.
- **Banco de dados:** projeto Supabase `cinetickets`, PostgreSQL 17.11, status ACTIVE_HEALTHY.
- **CORS:** a origem de produção `https://system-bilhetery-web.vercel.app` foi adicionada à configuração do backend. A prévia da correção do painel também foi incluída.
- **Pull requests:** PR #17 integrada à `main` para que respostas HTTP 401 sejam apresentadas no formulário sem provocar logout/reload automático; PR #18 integrada à branch do backend para alinhar CORS e proteger a tabela de imagens.

### 18.2 Migração de imagens em produção

A migration Flyway V3 (`V3__add_filme_images.sql`) foi aplicada com sucesso no banco de produção. O esquema passou para a versão 3 e a tabela `filme_imagens` está criada.

A tabela contém:
- identificador UUID;
- referência ao filme;
- tipo (`cartaz` ou `banner`);
- MIME type;
- tamanho em bytes;
- conteúdo binário `BYTEA`;
- data de atualização.

As colunas `tem_cartaz` e `tem_banner` também foram criadas na tabela `filmes`. A tabela `filme_imagens` está com Row Level Security (RLS) habilitado. O backend acessa os dados por sua conexão PostgreSQL server-side; não foram criadas políticas públicas para leitura direta dos bytes.

### 18.3 Segurança e pendências identificadas

O Supabase ainda sinaliza uma tabela de metadados do Flyway sem RLS: `public.flyway_schema_history`. A recomendação apresentada pelo painel é:

```sql
ALTER TABLE public.flyway_schema_history ENABLE ROW LEVEL SECURITY;
```

Essa alteração não foi aplicada automaticamente. Antes de executá-la, o responsável pelo banco deve decidir a política de acesso: sem policies, as roles `anon` e `authenticated` deixam de acessar essa tabela. A conexão administrativa usada pelo backend/Flyway deve continuar funcionando.

Os logs de inicialização também mostram a autoconfiguração de um usuário em memória do Spring Security, com senha de desenvolvimento gerada. O fluxo de login do CineTickets usa a implementação própria `AuthService`, o repositório `UsuarioRepository` e tokens JWT; a senha automática não é a credencial administrativa do projeto. Recomenda-se eliminar essa autoconfiguração em uma melhoria separada para deixar os logs de produção mais claros.

### 18.4 Roteiro atualizado da demonstração

1. Abrir o catálogo público e mostrar os filmes ativos carregados pela API.
2. Acessar o painel administrativo sem autenticação e demonstrar que os controles de gerenciamento ficam bloqueados.
3. Entrar com a conta administrativa de demonstração. Não projetar a senha nem o token.
4. Cadastrar um filme de teste com título, gênero, duração, classificação indicativa e sinopse.
5. Enviar um cartaz e um banner em JPG, PNG ou WebP, respeitando o limite de 5 MB por arquivo.
6. Salvar, atualizar a página e conferir se as imagens continuam disponíveis, comprovando persistência no banco.
7. Abrir o catálogo público e conferir o cartaz/banner retornados pela API.
8. Editar o filme e substituir apenas uma das imagens; verificar que a outra permanece.
9. Tentar salvar dados inválidos e explicar a resposta de validação exibida pelo sistema.
10. Desativar o filme de teste e demonstrar que ele deixa de aparecer no catálogo público, embora o registro permaneça no banco.

### 18.5 Checklist manual antes da apresentação

Os deploys de frontend e backend estão publicados e a migration V3 foi aplicada. Ainda é necessário executar a validação funcional no navegador, usando a conta administrativa do responsável:

- [ ] catálogo público abre e carrega filmes;
- [ ] painel administrativo permanece bloqueado antes do login;
- [ ] login administrativo funciona;
- [ ] cadastro de filme funciona sem recarregar o painel;
- [ ] edição de título e demais campos funciona e apresenta mensagens claras em caso de erro;
- [ ] upload de cartaz funciona;
- [ ] upload de banner funciona;
- [ ] imagens continuam disponíveis depois de atualizar a página;
- [ ] imagens aparecem no catálogo público;
- [ ] desativação remove o filme da listagem pública;
- [ ] fluxo continua funcionando após novo login.

Se qualquer teste falhar, registrar o horário, a tela/ação e a mensagem exibida. Nunca compartilhar senha, token JWT, URL JDBC com credenciais ou valores de variáveis secretas.

### 18.6 Limites que devem ser explicados na apresentação

O projeto possui catálogo, administração de filmes, autenticação administrativa e armazenamento persistente de imagens integrados ao backend e ao PostgreSQL. A seleção de assentos, o checkout e a visualização de ingressos continuam demonstrativos e usam armazenamento local do navegador. Ainda não existem reservas persistentes, bloqueio de assentos entre usuários, emissão real de ingressos ou processamento de pagamentos.

Essa distinção é importante para apresentar o resultado com precisão: o CineTickets é uma demonstração funcional do catálogo e da gestão administrativa, com uma jornada de compra prototipada, e não uma bilheteria comercial completa.
