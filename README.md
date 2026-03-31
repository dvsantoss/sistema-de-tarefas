# 📋 Sistema de Tarefas Web

Um sistema simples de gestão de tarefas desenvolvido em **Java** com **Spring Boot**, focado em aprender HTTP Fundamentals e arquitetura clean code.

## 🎯 O que é

Um aplicativo web onde você pode:
- ✅ Cadastrar novas tarefas
- ✅ Visualizar todas as suas tarefas
- ✅ Fazer login e gerenciar sessões
- ✅ Alternador de tema (claro/escuro) com persistência em cookies
- ✅ Autenticação básica com segurança contra Session Fixation

## 🔧 Tecnologias

- **Java 17** + **Spring Boot 3.x**
- **Jakarta Servlet API** (Servlet puro, sem dependências extras)
- **Tomcat** (embedded)
- **HTML5 + CSS3** (sem frameworks)
- **Maven** para build

## 🏗️ Arquitetura Limpa (4 Camadas)

```
Controller (HTTP)
    ↓
Service (Lógica de Negócio)
    ↓
Repository (Acesso a Dados)
    ↓
Model (Entidades)
```

**Cada camada tem responsabilidade específica:**

- **Model** (`Tarefa.java`): Entidade simples com ID e título
- **Repository** (`TarefaRepository.java`): Acesso aos dados (ArrayList em memória)
- **Service** (`TarefaService.java`): Validações e regras de negócio (Java puro, sem Servlet)
- **Controller** (`TarefasController.java`): Orquestra requisições HTTP (thin controller)
- **View** (`TarefaHtmlView.java`): Renderiza HTML centralizado
- **Auth** (`AuthService.java` + `LoginController.java`): Sistema de autenticação separado

## 🚀 Como rodar

### Pré-requisitos
- Java 17 ou superior
- Maven instalado

### Passos

1. **Clone o repositório**
```bash
git clone https://github.com/seu-usuario/sistema-tarefas.git
cd sistema-tarefas
```

2. **Compile o projeto**
```bash
mvn clean compile
```

3. **Inicie a aplicação**
```bash
mvn spring-boot:run
```

Ou com Maven wrapper (Windows):
```bash
mvnw spring-boot:run
```

A aplicação rodará em: **http://localhost:8080**

## 🔑 Credenciais de Teste

Para fazer login no sistema:

- **Email**: `admin@ufrn.br`
- **Senha**: `senha123`

Após login, você acessa a página de tarefas em `/tarefas`

## 🌐 Endpoints Principais

| Endpoint | Método | Descrição |
|----------|--------|-----------|
| `/login` | GET/POST | Página de login |
| `/dashboard` | GET | Página inicial pós-login |
| `/tarefas` | GET/POST | Exibir e cadastrar tarefas |
| `/preferencias` | GET/POST | Alterar tema (claro/escuro) |
| `/logout` | GET | Fazer logout |

## 💡 Recursos Implementados

### Content Negotiation
- JSON quando `Accept: application/json`
- HTML quando `Accept: text/html`

### Cookies & Sessões
- Tema persistido em cookie (7 dias)
- Sessão segura com `changeSessionId()` (contra Session Fixation)

### Filtros & Segurança
- Filtro de autenticação em rotas protegidas
- Bloqueio de User-Agent (Insomnia/Postman recebem 403)
- Validação de entrada básica

### PRG Pattern (Post/Redirect/Get)
- Após POST bem-sucedido, redireciona com 303
- Evita resubmissão de formulários

## 📁 Estrutura de Pastas

```
src/main/java/br/ufrn/eaj/tarefas/
├── Tarefa.java                    # Modelo de dados
├── TarefaRepository.java          # Camada de dados
├── TarefaService.java             # Lógica de negócio
├── TarefaHtmlView.java            # Renderização HTML
├── TarefasController.java         # Controlador HTTP thin
├── LoginController.java           # Autenticação e sessão
├── AuthService.java               # Validação de credenciais
├── PreferenciasController.java    # Alternador de tema
├── AutenticacaoFilter.java        # Filtro de segurança
├── SecurityConfig.java            # Configuração de filtros
└── SistemaTarefasApplication.java # Entrada Spring Boot
```

## 🎓 Por que Arquitetura em Camadas?

- **Separação de Responsabilidades**: Cada classe faz UMA coisa bem
- **Testabilidade**: Service pode ser testado sem Servlet
- **Reusabilidade**: Service usado por múltiplos controllers
- **Manutenibilidade**: Mudanças em dados não afetam HTTP
- **Escalabilidade**: Fácil adicionar novo controller ou repository

## 📚 Conceitos HTTP Aprendidos

- Métodos HTTP (GET, POST, PUT, DELETE)
- Status Codes (200, 303, 400, 401, 403, 405)
- Headers (Accept, Content-Type, Set-Cookie, Location)
- Request/Response cycle
- Cookies (persistência, HttpOnly, SameSite)
- Sessões (HttpSession, changeSessionId)
- Content Negotiation (Accept header)
- Filters & Interceptors
