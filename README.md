# Desafio AcademiaDev — Clean Architecture em Java 17

## Integrantes da Dupla

- **Maria Eduarda Machado Silva** — GU3055469
- **Halan William da Costa Sousa** — GU3054071

---

## Sobre o Projeto

Protótipo de linha de comando (CLI) da plataforma de cursos online por assinatura **AcademiaDev**, desenvolvido em **Java 17 puro** (sem frameworks e sem banco de dados), seguindo rigorosamente os princípios da **Clean Architecture** e a **Regra da Dependência** (`main -> infrastructure -> application -> domain`).

### Funcionalidades Implementadas

- **Autenticação simples por email** com perfis e menus distintos para `Admin` e `Student`.
- **Operações gerais:** consultar catálogo de cursos ativos e abrir tickets de suporte.
- **Operações de Administrador (`Admin`):**
  - Ativar/inativar cursos existentes.
  - Alterar o plano de assinatura de alunos (`BasicPlan` ↔ `PremiumPlan`).
  - Atender tickets de suporte em ordem rigorosa **FIFO** (`ArrayDeque`).
  - Gerar os 5 relatórios analíticos com **Stream API** dentro dos casos de uso.
  - Exportar dados (Cursos, Alunos ou Matrículas) para **CSV em memória (`String`)** usando **Reflection**, com escolha dinâmica de colunas em tempo de execução.
- **Operações de Aluno (`Student`):**
  - Matricular-se em cursos ativos respeitando o limite do plano e impedindo matrícula duplicada.
  - Consultar matrículas e progresso.
  - Atualizar progresso (`0` a `100%`).
  - Cancelar matrícula (liberando vaga no `BasicPlan`).

---

## Como Compilar e Executar

**Pré-requisito:** JDK 17 ou superior (`javac` e `java` disponíveis no terminal).

### Windows (PowerShell)

```powershell
# Compilar (compatível com Java 17)
$files = (Get-ChildItem -Path src -Recurse -Filter *.java).FullName
javac --release 17 -encoding UTF-8 -d out $files

# Executar
java -cp out com.academiadev.main.Main
```

### Linux / macOS (Bash)

```bash
# Compilar
javac --release 17 -encoding UTF-8 -d out $(find src -name "*.java")

# Executar
java -cp out com.academiadev.main.Main
```

---

## Emails Pré-cadastrados para Teste (`InitialData`)

A aplicação já inicia populada em memória pela classe [`InitialData.java`](src/com/academiadev/main/InitialData.java):

| Perfil | Nome | Email para Login | Plano | Estado Inicial |
| :--- | :--- | :--- | :--- | :--- |
| **Admin** | Ana Administradora | `admin@academiadev.com` | — | Acesso total (cursos, planos, fila FIFO, relatórios e CSV) |
| **Student** | Maria Eduarda | `maria@academiadev.com` | `BasicPlan` | 2 matrículas ativas (`Java Fundamentos` 60%, `Estruturas de Dados em Java` 20%) — ideal para testar o limite de 3 cursos e o erro do 4º curso |
| **Student** | João Souza | `joao@academiadev.com` | `BasicPlan` | 0 matrículas ativas |
| **Student** | Halan William | `halan@academiadev.com` | `PremiumPlan` | 3 matrículas ativas (`Java Fundamentos` 100%, `Clean Architecture na Pratica` 80%, `Programacao Funcional com Streams` 40%) |

### Cursos Pré-cadastrados

- `Java Fundamentos` (`BEGINNER`, `ACTIVE`, instrutor `Carlos Mendes`, 40h)
- `Estruturas de Dados em Java` (`INTERMEDIATE`, `ACTIVE`, instrutor `Carlos Mendes`, 50h)
- `Programacao Funcional com Streams` (`INTERMEDIATE`, `ACTIVE`, instrutor `Fernanda Lima`, 25h)
- `Clean Architecture na Pratica` (`ADVANCED`, `ACTIVE`, instrutor `Otavio Lemos`, 30h)
- `Arquitetura Legada Monolitica` (`ADVANCED`, `INACTIVE`, instrutor `Roberto Dias`, 20h) — útil para testar o bloqueio de matrícula em curso inativo e a exclusão do instrutor no relatório de instrutores ativos.

### Tickets Iniciais na Fila (FIFO)

1. `Duvida sobre plano Basic` (`maria@academiadev.com`)
2. `Certificado de conclusao` (`halan@academiadev.com`)

---

## Estrutura de Pacotes

```text
src/com/academiadev/
├── domain/
│   ├── enums/             # CourseStatus, DifficultyLevel
│   ├── exceptions/        # BusinessException, EnrollmentException
│   └── entities/          # Course, User, Admin, Student, SubscriptionPlan, BasicPlan, PremiumPlan, Enrollment, SupportTicket
├── application/
│   ├── repositories/      # CourseRepository, UserRepository, EnrollmentRepository, SupportTicketQueue
│   └── usecases/          # 18 casos de uso isolados (operações + 5 relatórios com Stream API)
├── infrastructure/
│   ├── persistence/       # Implementações em memória (Map, List, ArrayDeque)
│   ├── utils/             # GenericCsvExporter (Reflection)
│   └── ui/                # ConsoleView e ConsoleController
└── main/                  # InitialData e Main (Composition Root)
```

---

## Diagrama de Classes UML (Mermaid)

```mermaid
classDiagram
    direction TB

    namespace domain {
        class CourseStatus {
            <<enumeration>>
            ACTIVE
            INACTIVE
        }

        class DifficultyLevel {
            <<enumeration>>
            BEGINNER
            INTERMEDIATE
            ADVANCED
        }

        class BusinessException {
            <<exception>>
        }

        class EnrollmentException {
            <<exception>>
        }

        class SubscriptionPlan {
            <<interface>>
            +getName() String
            +canEnroll(currentActiveEnrollments: int) boolean
        }

        class BasicPlan {
            +MAX_ACTIVE_COURSES: int = 3
            +getName() String
            +canEnroll(currentActiveEnrollments: int) boolean
        }

        class PremiumPlan {
            +getName() String
            +canEnroll(currentActiveEnrollments: int) boolean
        }

        class User {
            <<abstract>>
            -name: String
            -email: String
            +getName() String
            +getEmail() String
            +isAdmin()* boolean
        }

        class Admin {
            +isAdmin() boolean
        }

        class Student {
            -subscriptionPlan: SubscriptionPlan
            +getSubscriptionPlan() SubscriptionPlan
            +changeSubscriptionPlan(newPlan: SubscriptionPlan) void
            +canEnroll(currentActiveEnrollments: int) boolean
            +isAdmin() boolean
        }

        class Course {
            -title: String
            -description: String
            -instructorName: String
            -durationInHours: int
            -difficultyLevel: DifficultyLevel
            -status: CourseStatus
            +isActive() boolean
            +activate() void
            +deactivate() void
            +changeStatus(newStatus: CourseStatus) void
        }

        class Enrollment {
            -student: Student
            -course: Course
            -progress: double
            +getStudent() Student
            +getCourse() Course
            +getProgress() double
            +updateProgress(newProgress: double) void
        }

        class SupportTicket {
            -title: String
            -message: String
            -authorEmail: String
        }
    }

    namespace application {
        class CourseRepository {
            <<interface>>
            +save(course: Course) void
            +findByTitle(title: String) Optional~Course~
            +findAll() List~Course~
            +findByDifficultyLevel(level: DifficultyLevel) List~Course~
        }

        class UserRepository {
            <<interface>>
            +save(user: User) void
            +findByEmail(email: String) Optional~User~
            +findAll() List~User~
        }

        class EnrollmentRepository {
            <<interface>>
            +save(enrollment: Enrollment) void
            +delete(enrollment: Enrollment) void
            +findAll() List~Enrollment~
            +findByStudent(student: Student) List~Enrollment~
            +findByStudentAndCourse(student: Student, course: Course) Optional~Enrollment~
            +countActiveByStudent(student: Student) int
        }

        class SupportTicketQueue {
            <<interface>>
            +addTicket(ticket: SupportTicket) void
            +nextTicket() Optional~SupportTicket~
            +isEmpty() boolean
            +size() int
        }

        class AutenticarUsuarioUseCase {
            +execute(email: String) User
        }
        class ConsultarCatalogoCursosUseCase {
            +execute() List~Course~
        }
        class AbrirTicketUseCase {
            +execute(author: User, title: String, message: String) SupportTicket
        }
        class AlterarStatusCursoUseCase {
            +execute(requester: User, courseTitle: String, newStatus: CourseStatus) Course
        }
        class AlterarPlanoAlunoUseCase {
            +execute(requester: User, studentEmail: String, newPlan: SubscriptionPlan) Student
        }
        class AtenderTicketUseCase {
            +execute(requester: User) SupportTicket
        }
        class ListarTodosCursosUseCase {
            +execute() List~Course~
        }
        class ListarAlunosUseCase {
            +execute() List~Student~
        }
        class ListarTodasMatriculasUseCase {
            +execute() List~Enrollment~
        }
        class MatricularAlunoUseCase {
            +execute(student: Student, courseTitle: String) Enrollment
        }
        class ConsultarMatriculasAlunoUseCase {
            +execute(student: Student) List~Enrollment~
        }
        class AtualizarProgressoUseCase {
            +execute(student: Student, courseTitle: String, newProgress: double) Enrollment
        }
        class CancelarMatriculaUseCase {
            +execute(student: Student, courseTitle: String) void
        }
        class GerarRelatorioCursosPorNivelUseCase {
            +execute(level: DifficultyLevel) List~Course~
        }
        class GerarRelatorioInstrutoresAtivosUseCase {
            +execute() Set~String~
        }
        class GerarRelatorioAlunosPorPlanoUseCase {
            +execute() Map~SubscriptionPlan, List~Student~~
        }
        class GerarRelatorioMediaProgressoUseCase {
            +execute() double
        }
        class GerarRelatorioAlunoComMaisMatriculasUseCase {
            +execute() Optional~Student~
        }
    }

    namespace infrastructure {
        class CourseRepositoryEmMemoria {
            -coursesByTitle: Map~String, Course~
        }
        class UserRepositoryEmMemoria {
            -usersByEmail: Map~String, User~
        }
        class EnrollmentRepositoryEmMemoria {
            -enrollments: List~Enrollment~
        }
        class SupportTicketQueueEmMemoria {
            -queue: Queue~SupportTicket~
        }
        class GenericCsvExporter {
            +export(data: List~T~, selectedColumns: List~String~) String
            +getAvailableFields(clazz: Class) List~String~
        }
        class ConsoleView {
            +showAdminMenu(admin: User) void
            +showStudentMenu(student: Student) void
            +showCourses(header: String, courses: List~Course~) void
            +showCsvOutput(csv: String) void
            +showError(message: String) void
        }
        class ConsoleController {
            +start() void
        }
    }

    namespace main {
        class InitialData {
            +populate(courseRepo, userRepo, enrollmentRepo, ticketQueue)$ void
        }
        class Main {
            +main(args: String[])$ void
        }
    }

    %% Relacoes no Domain
    BusinessException <|-- EnrollmentException
    SubscriptionPlan <|.. BasicPlan
    SubscriptionPlan <|.. PremiumPlan
    User <|-- Admin
    User <|-- Student
    Student --> SubscriptionPlan : possui
    Course --> CourseStatus : status
    Course --> DifficultyLevel : nivel
    Enrollment --> Student : aluno
    Enrollment --> Course : curso

    %% Inversao de Dependencia (Infrastructure implementa Application)
    CourseRepository <|.. CourseRepositoryEmMemoria
    UserRepository <|.. UserRepositoryEmMemoria
    EnrollmentRepository <|.. EnrollmentRepositoryEmMemoria
    SupportTicketQueue <|.. SupportTicketQueueEmMemoria

    %% UseCases dependem apenas de interfaces de repositorio
    AutenticarUsuarioUseCase --> UserRepository
    AlterarPlanoAlunoUseCase --> UserRepository
    ListarAlunosUseCase --> UserRepository
    GerarRelatorioAlunosPorPlanoUseCase --> UserRepository

    ConsultarCatalogoCursosUseCase --> CourseRepository
    AlterarStatusCursoUseCase --> CourseRepository
    ListarTodosCursosUseCase --> CourseRepository
    GerarRelatorioCursosPorNivelUseCase --> CourseRepository
    GerarRelatorioInstrutoresAtivosUseCase --> CourseRepository

    AbrirTicketUseCase --> SupportTicketQueue
    AtenderTicketUseCase --> SupportTicketQueue

    MatricularAlunoUseCase --> CourseRepository
    MatricularAlunoUseCase --> EnrollmentRepository
    ConsultarMatriculasAlunoUseCase --> EnrollmentRepository
    AtualizarProgressoUseCase --> CourseRepository
    AtualizarProgressoUseCase --> EnrollmentRepository
    CancelarMatriculaUseCase --> CourseRepository
    CancelarMatriculaUseCase --> EnrollmentRepository
    ListarTodasMatriculasUseCase --> EnrollmentRepository
    GerarRelatorioMediaProgressoUseCase --> EnrollmentRepository
    GerarRelatorioAlunoComMaisMatriculasUseCase --> EnrollmentRepository

    %% Camada UI (Controller chama apenas UseCases, View e CSV Exporter)
    ConsoleController --> ConsoleView
    ConsoleController --> GenericCsvExporter
    ConsoleController --> AutenticarUsuarioUseCase
    ConsoleController --> MatricularAlunoUseCase
    ConsoleController --> GerarRelatorioCursosPorNivelUseCase
    ConsoleController --> ListarTodosCursosUseCase

    %% Composition Root (Main liga todas as camadas)
    Main ..> InitialData
    Main ..> CourseRepositoryEmMemoria
    Main ..> UserRepositoryEmMemoria
    Main ..> EnrollmentRepositoryEmMemoria
    Main ..> SupportTicketQueueEmMemoria
    Main ..> ConsoleController
    Main ..> ConsoleView
    Main ..> GenericCsvExporter
```

---

## Justificativa de Design (Clean Architecture)

O projeto foi desenhado em torno da **Regra da Dependência** definida por Robert C. Martin (*The Clean Architecture*): todas as dependências de código-fonte apontam estritamente **para dentro** (`main -> infrastructure -> application -> domain`).

### 1. Como a Injeção de Dependência foi feita no `Main.java`

- `Main.java` atua como a **Raiz de Composição (*Composition Root*)** — o único ponto do sistema que conhece as implementações concretas de todas as camadas.
- Primeiro, `Main` instancia as implementações concretas de persistência em memória (`CourseRepositoryEmMemoria`, `UserRepositoryEmMemoria`, `EnrollmentRepositoryEmMemoria` e `SupportTicketQueueEmMemoria`), referenciando-as sempre pelas interfaces definidas em `application.repositories`.
- Em seguida, `InitialData.populate(...)` carrega o cenário inicial usando essas abstrações.
- Cada caso de uso (`application.usecases`) recebe somente as interfaces de repositório de que precisa via **construtor**.
- Por fim, `ConsoleController` recebe o `Scanner`, a `ConsoleView`, o `GenericCsvExporter` e todos os casos de uso via construtor. Nenhuma classe de negócio dá `new` em repositórios ou detalhes de infraestrutura.

### 2. Como a camada `domain` foi mantida pura

- As classes em `com.academiadev.domain.*` não possuem nenhum `import` de `application`, `infrastructure` ou `main` — dependem exclusivamente da biblioteca padrão do Java (`java.util.Objects`).
- As regras de negócio críticas residem diretamente nas entidades:
  - `Student.canEnroll(int currentActiveEnrollments)` delega polimorficamente para `SubscriptionPlan` (`BasicPlan` verifica `< 3`; `PremiumPlan` retorna `true`).
  - `Course.isActive()`, `activate()`, `deactivate()` e `changeStatus(...)` encapsulam o ciclo de vida do curso.
  - `Enrollment` inicializa o progresso em `0.0` e valida rigorosamente o intervalo `[0, 100]` em `updateProgress(...)`.
  - `BasicPlan` e `PremiumPlan` sobrescrevem `equals` e `hashCode` para garantir agrupamento correto por plano no `Collectors.groupingBy(...)`.
- As exceções customizadas (`BusinessException` e `EnrollmentException`) ficam no domínio e são lançadas por entidades e casos de uso, nunca capturadas ou exibidas com `System.out` dentro das camadas internas.

### 3. Como os detalhes (CSV e Persistência em Memória) foram isolados na camada `infrastructure`

- **Persistência em memória (`infrastructure.persistence`):** aplica o **Princípio da Inversão de Dependência (DIP)**. A camada `application` define as interfaces (`CourseRepository`, `UserRepository`, `EnrollmentRepository`, `SupportTicketQueue`) e a `infrastructure` fornece as implementações com `Map<String, Course>`, `Map<String, User>`, `List<Enrollment>` e `ArrayDeque<SupportTicket>`. Caso a AcademiaDev decida migrar para PostgreSQL/JPA no futuro, basta criar novas implementações em `infrastructure.persistence` e trocá-las no `Main.java`, sem alterar uma linha em `domain` ou `application`.
- **Exportação CSV com Reflection (`infrastructure.utils.GenericCsvExporter`):** Reflection e formatação de arquivo CSV são detalhes técnicos de entrega/infraestrutura. A camada `application` não importa nem sabe da existência de `GenericCsvExporter`. O `ConsoleController` (em `infrastructure.ui`) chama um caso de uso (por exemplo, `ListarTodosCursosUseCase`, `ListarAlunosUseCase` ou `ListarTodasMatriculasUseCase`) para obter a lista de entidades e entrega essa lista juntamente com as colunas escolhidas dinamicamente para `GenericCsvExporter.export(...)`. O exportador percorre a hierarquia de superclasses via Reflection para suportar atributos herdados (como `name` e `email` de `User` ao exportar `Student`).
- **Separação UI (`ConsoleController` × `ConsoleView`):** `ConsoleController` nunca acessa repositórios diretamente — todas as operações passam por casos de uso — e traduz exceções (`EnrollmentException`, `BusinessException`, `IllegalArgumentException`) em mensagens amigáveis. `ConsoleView` é puramente passiva e apenas imprime menus e resultados no console.

---

## Decisões para Pontos Ambíguos da Especificação

1. **Definição de "matrícula ativa":** considerou-se ativa toda matrícula vigente presente no `EnrollmentRepository` (não cancelada). Ao cancelar uma matrícula, ela é removida do repositório, liberando imediatamente uma vaga no `BasicPlan`, independentemente de o progresso ter atingido 100% ou de o curso ser inativado posteriormente.
2. **Rebaixamento de plano (`PremiumPlan` → `BasicPlan`):** se um aluno possuir mais de 3 matrículas ativas e tiver o plano alterado para `BasicPlan`, suas matrículas já existentes são preservadas; ele apenas fica impedido de realizar novas matrículas até cancelar cursos suficientes para ficar abaixo de 3.
3. **Unicidade de `title` (curso) e `email` (usuário):** as chaves nos `Map`s de persistência são normalizadas com `trim().toLowerCase()`, impedindo duplicidades por diferença de maiúsculas/minúsculas e facilitando a busca via console.
4. **Relatórios com base vazia ou empate:** a média geral de progresso retorna `0.0` quando não há matrículas; o relatório de aluno com mais matrículas ativas retorna `Optional.empty()` se não houver matrículas (e um dos alunos empatados via `Stream.max` em caso de empate).
5. **Autor em `SupportTicket`:** além dos campos `title` e `message` exigidos na especificação, `SupportTicket` armazena `authorEmail` para identificar quem abriu o chamado durante o atendimento pelo administrador.
