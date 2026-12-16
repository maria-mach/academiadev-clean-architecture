package com.academiadev.infrastructure.ui;

import com.academiadev.application.usecases.AbrirTicketUseCase;
import com.academiadev.application.usecases.AlterarPlanoAlunoUseCase;
import com.academiadev.application.usecases.AlterarStatusCursoUseCase;
import com.academiadev.application.usecases.AtenderTicketUseCase;
import com.academiadev.application.usecases.AtualizarProgressoUseCase;
import com.academiadev.application.usecases.AutenticarUsuarioUseCase;
import com.academiadev.application.usecases.CancelarMatriculaUseCase;
import com.academiadev.application.usecases.ConsultarCatalogoCursosUseCase;
import com.academiadev.application.usecases.ConsultarMatriculasAlunoUseCase;
import com.academiadev.application.usecases.GerarRelatorioAlunoComMaisMatriculasUseCase;
import com.academiadev.application.usecases.GerarRelatorioAlunosPorPlanoUseCase;
import com.academiadev.application.usecases.GerarRelatorioCursosPorNivelUseCase;
import com.academiadev.application.usecases.GerarRelatorioInstrutoresAtivosUseCase;
import com.academiadev.application.usecases.GerarRelatorioMediaProgressoUseCase;
import com.academiadev.application.usecases.ListarAlunosUseCase;
import com.academiadev.application.usecases.ListarTodasMatriculasUseCase;
import com.academiadev.application.usecases.ListarTodosCursosUseCase;
import com.academiadev.application.usecases.MatricularAlunoUseCase;
import com.academiadev.domain.entities.BasicPlan;
import com.academiadev.domain.entities.Course;
import com.academiadev.domain.entities.Enrollment;
import com.academiadev.domain.entities.PremiumPlan;
import com.academiadev.domain.entities.Student;
import com.academiadev.domain.entities.SubscriptionPlan;
import com.academiadev.domain.entities.SupportTicket;
import com.academiadev.domain.entities.User;
import com.academiadev.domain.enums.CourseStatus;
import com.academiadev.domain.enums.DifficultyLevel;
import com.academiadev.domain.exceptions.BusinessException;
import com.academiadev.domain.exceptions.EnrollmentException;
import com.academiadev.infrastructure.utils.GenericCsvExporter;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;
import java.util.Set;

public class ConsoleController {

    private final Scanner scanner;
    private final ConsoleView view;
    private final GenericCsvExporter csvExporter;

    private final AutenticarUsuarioUseCase autenticarUsuarioUseCase;
    private final ConsultarCatalogoCursosUseCase consultarCatalogoCursosUseCase;
    private final AbrirTicketUseCase abrirTicketUseCase;
    private final AlterarStatusCursoUseCase alterarStatusCursoUseCase;
    private final AlterarPlanoAlunoUseCase alterarPlanoAlunoUseCase;
    private final AtenderTicketUseCase atenderTicketUseCase;
    private final ListarTodosCursosUseCase listarTodosCursosUseCase;
    private final ListarAlunosUseCase listarAlunosUseCase;
    private final ListarTodasMatriculasUseCase listarTodasMatriculasUseCase;
    private final MatricularAlunoUseCase matricularAlunoUseCase;
    private final ConsultarMatriculasAlunoUseCase consultarMatriculasAlunoUseCase;
    private final AtualizarProgressoUseCase atualizarProgressoUseCase;
    private final CancelarMatriculaUseCase cancelarMatriculaUseCase;
    private final GerarRelatorioCursosPorNivelUseCase relatorioCursosPorNivelUseCase;
    private final GerarRelatorioInstrutoresAtivosUseCase relatorioInstrutoresAtivosUseCase;
    private final GerarRelatorioAlunosPorPlanoUseCase relatorioAlunosPorPlanoUseCase;
    private final GerarRelatorioMediaProgressoUseCase relatorioMediaProgressoUseCase;
    private final GerarRelatorioAlunoComMaisMatriculasUseCase relatorioAlunoComMaisMatriculasUseCase;

    public ConsoleController(
            Scanner scanner,
            ConsoleView view,
            GenericCsvExporter csvExporter,
            AutenticarUsuarioUseCase autenticarUsuarioUseCase,
            ConsultarCatalogoCursosUseCase consultarCatalogoCursosUseCase,
            AbrirTicketUseCase abrirTicketUseCase,
            AlterarStatusCursoUseCase alterarStatusCursoUseCase,
            AlterarPlanoAlunoUseCase alterarPlanoAlunoUseCase,
            AtenderTicketUseCase atenderTicketUseCase,
            ListarTodosCursosUseCase listarTodosCursosUseCase,
            ListarAlunosUseCase listarAlunosUseCase,
            ListarTodasMatriculasUseCase listarTodasMatriculasUseCase,
            MatricularAlunoUseCase matricularAlunoUseCase,
            ConsultarMatriculasAlunoUseCase consultarMatriculasAlunoUseCase,
            AtualizarProgressoUseCase atualizarProgressoUseCase,
            CancelarMatriculaUseCase cancelarMatriculaUseCase,
            GerarRelatorioCursosPorNivelUseCase relatorioCursosPorNivelUseCase,
            GerarRelatorioInstrutoresAtivosUseCase relatorioInstrutoresAtivosUseCase,
            GerarRelatorioAlunosPorPlanoUseCase relatorioAlunosPorPlanoUseCase,
            GerarRelatorioMediaProgressoUseCase relatorioMediaProgressoUseCase,
            GerarRelatorioAlunoComMaisMatriculasUseCase relatorioAlunoComMaisMatriculasUseCase) {
        this.scanner = scanner;
        this.view = view;
        this.csvExporter = csvExporter;
        this.autenticarUsuarioUseCase = autenticarUsuarioUseCase;
        this.consultarCatalogoCursosUseCase = consultarCatalogoCursosUseCase;
        this.abrirTicketUseCase = abrirTicketUseCase;
        this.alterarStatusCursoUseCase = alterarStatusCursoUseCase;
        this.alterarPlanoAlunoUseCase = alterarPlanoAlunoUseCase;
        this.atenderTicketUseCase = atenderTicketUseCase;
        this.listarTodosCursosUseCase = listarTodosCursosUseCase;
        this.listarAlunosUseCase = listarAlunosUseCase;
        this.listarTodasMatriculasUseCase = listarTodasMatriculasUseCase;
        this.matricularAlunoUseCase = matricularAlunoUseCase;
        this.consultarMatriculasAlunoUseCase = consultarMatriculasAlunoUseCase;
        this.atualizarProgressoUseCase = atualizarProgressoUseCase;
        this.cancelarMatriculaUseCase = cancelarMatriculaUseCase;
        this.relatorioCursosPorNivelUseCase = relatorioCursosPorNivelUseCase;
        this.relatorioInstrutoresAtivosUseCase = relatorioInstrutoresAtivosUseCase;
        this.relatorioAlunosPorPlanoUseCase = relatorioAlunosPorPlanoUseCase;
        this.relatorioMediaProgressoUseCase = relatorioMediaProgressoUseCase;
        this.relatorioAlunoComMaisMatriculasUseCase = relatorioAlunoComMaisMatriculasUseCase;
    }

    public void start() {
        view.showWelcome();
        boolean running = true;
        while (running) {
            view.showLoginMenu();
            String option = readLine();
            if (option == null) {
                break;
            }
            switch (option) {
                case "1" -> handleLogin();
                case "0" -> {
                    view.showInfo("Encerrando o sistema AcademiaDev. Ate logo!");
                    running = false;
                }
                default -> view.showError("Opcao invalida. Tente novamente.");
            }
        }
    }

    private void handleLogin() {
        view.showPrompt("Digite seu email: ");
        String email = readLine();
        if (email == null) {
            return;
        }
        try {
            User user = autenticarUsuarioUseCase.execute(email);
            view.showSuccess("Login realizado com sucesso! Bem-vindo(a), " + user.getName() + ".");
            if (user.isAdmin()) {
                runAdminLoop(user);
            } else if (user instanceof Student student) {
                runStudentLoop(student);
            }
        } catch (BusinessException e) {
            view.showError(e.getMessage());
        }
    }

    private void runAdminLoop(User admin) {
        boolean loggedIn = true;
        while (loggedIn) {
            view.showAdminMenu(admin);
            String option = readLine();
            if (option == null) {
                break;
            }
            try {
                switch (option) {
                    case "1" -> handleCatalog();
                    case "2" -> handleChangeCourseStatus(admin);
                    case "3" -> handleChangeStudentPlan(admin);
                    case "4" -> handleOpenTicket(admin);
                    case "5" -> handleProcessTicket(admin);
                    case "6" -> runReportsLoop();
                    case "7" -> runExportLoop();
                    case "0" -> {
                        view.showInfo("Logout realizado.");
                        loggedIn = false;
                    }
                    default -> view.showError("Opcao invalida. Tente novamente.");
                }
            } catch (BusinessException | IllegalArgumentException e) {
                view.showError(e.getMessage());
            }
        }
    }

    private void runStudentLoop(Student student) {
        boolean loggedIn = true;
        while (loggedIn) {
            view.showStudentMenu(student);
            String option = readLine();
            if (option == null) {
                break;
            }
            try {
                switch (option) {
                    case "1" -> handleCatalog();
                    case "2" -> handleEnroll(student);
                    case "3" -> handleListMyEnrollments(student);
                    case "4" -> handleUpdateProgress(student);
                    case "5" -> handleCancelEnrollment(student);
                    case "6" -> handleOpenTicket(student);
                    case "0" -> {
                        view.showInfo("Logout realizado.");
                        loggedIn = false;
                    }
                    default -> view.showError("Opcao invalida. Tente novamente.");
                }
            } catch (EnrollmentException e) {
                view.showError("Matricula: " + e.getMessage());
            } catch (BusinessException | IllegalArgumentException e) {
                view.showError(e.getMessage());
            }
        }
    }

    private void handleCatalog() {
        List<Course> activeCourses = consultarCatalogoCursosUseCase.execute();
        view.showCourses("CATALOGO DE CURSOS ATIVOS", activeCourses);
    }

    private void handleChangeCourseStatus(User admin) {
        List<Course> allCourses = listarTodosCursosUseCase.execute();
        view.showCourses("TODOS OS CURSOS CADASTRADOS", allCourses);

        view.showPrompt("Digite o titulo exato do curso: ");
        String title = readLine();
        if (title == null) {
            return;
        }
        view.showPrompt("Novo status (ACTIVE ou INACTIVE): ");
        String statusInput = readLine();
        if (statusInput == null) {
            return;
        }

        CourseStatus newStatus;
        try {
            newStatus = CourseStatus.valueOf(statusInput.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            view.showError("Status invalido. Informe ACTIVE ou INACTIVE.");
            return;
        }

        Course updated = alterarStatusCursoUseCase.execute(admin, title, newStatus);
        view.showSuccess("Status do curso '" + updated.getTitle() + "' alterado para " + updated.getStatus() + ".");
    }

    private void handleChangeStudentPlan(User admin) {
        List<Student> students = listarAlunosUseCase.execute();
        view.showStudents("ALUNOS CADASTRADOS", students);

        view.showPrompt("Digite o email do aluno: ");
        String email = readLine();
        if (email == null) {
            return;
        }
        view.showPrompt("Novo plano (1 - BasicPlan | 2 - PremiumPlan): ");
        String planInput = readLine();
        if (planInput == null) {
            return;
        }

        SubscriptionPlan newPlan = switch (planInput.trim().toUpperCase(Locale.ROOT)) {
            case "1", "BASIC", "BASICPLAN" -> new BasicPlan();
            case "2", "PREMIUM", "PREMIUMPLAN" -> new PremiumPlan();
            default -> throw new IllegalArgumentException("Plano invalido. Escolha 1 (BasicPlan) ou 2 (PremiumPlan).");
        };

        Student updated = alterarPlanoAlunoUseCase.execute(admin, email, newPlan);
        view.showSuccess("Plano de " + updated.getName() + " alterado para " + updated.getSubscriptionPlan().getName() + ".");
    }

    private void handleOpenTicket(User author) {
        view.showPrompt("Titulo do ticket: ");
        String title = readLine();
        if (title == null) {
            return;
        }
        view.showPrompt("Mensagem do ticket: ");
        String message = readLine();
        if (message == null) {
            return;
        }

        SupportTicket ticket = abrirTicketUseCase.execute(author, title, message);
        view.showSuccess("Ticket '" + ticket.getTitle() + "' adicionado a fila de atendimento.");
    }

    private void handleProcessTicket(User admin) {
        SupportTicket ticket = atenderTicketUseCase.execute(admin);
        view.showTicket("TICKET ATENDIDO (FIFO)", ticket);
    }

    private void handleEnroll(Student student) {
        handleCatalog();
        view.showPrompt("Digite o titulo do curso para se matricular: ");
        String title = readLine();
        if (title == null) {
            return;
        }
        Enrollment enrollment = matricularAlunoUseCase.execute(student, title);
        view.showSuccess("Matricula realizada no curso '" + enrollment.getCourse().getTitle()
                + "' com progresso inicial de 0.0%.");
    }

    private void handleListMyEnrollments(Student student) {
        List<Enrollment> enrollments = consultarMatriculasAlunoUseCase.execute(student);
        view.showEnrollments(enrollments);
    }

    private void handleUpdateProgress(Student student) {
        handleListMyEnrollments(student);
        view.showPrompt("Digite o titulo do curso: ");
        String title = readLine();
        if (title == null) {
            return;
        }
        view.showPrompt("Novo percentual de progresso (0 a 100): ");
        String progressInput = readLine();
        if (progressInput == null) {
            return;
        }

        double progress;
        try {
            progress = Double.parseDouble(progressInput.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            view.showError("Valor numerico invalido para progresso.");
            return;
        }

        Enrollment updated = atualizarProgressoUseCase.execute(student, title, progress);
        view.showSuccess(String.format(Locale.US,
                "Progresso no curso '%s' atualizado para %.1f%%.",
                updated.getCourse().getTitle(),
                updated.getProgress()));
    }

    private void handleCancelEnrollment(Student student) {
        handleListMyEnrollments(student);
        view.showPrompt("Digite o titulo do curso para cancelar a matricula: ");
        String title = readLine();
        if (title == null) {
            return;
        }
        cancelarMatriculaUseCase.execute(student, title);
        view.showSuccess("Matricula cancelada com sucesso no curso '" + title.trim() + "'.");
    }

    private void runReportsLoop() {
        boolean inReports = true;
        while (inReports) {
            view.showReportsMenu();
            String option = readLine();
            if (option == null) {
                break;
            }
            try {
                switch (option) {
                    case "1" -> handleReportCoursesByLevel();
                    case "2" -> {
                        Set<String> instructors = relatorioInstrutoresAtivosUseCase.execute();
                        view.showUniqueInstructors(instructors);
                    }
                    case "3" -> {
                        Map<SubscriptionPlan, List<Student>> grouped = relatorioAlunosPorPlanoUseCase.execute();
                        view.showStudentsGroupedByPlan(grouped);
                    }
                    case "4" -> {
                        double average = relatorioMediaProgressoUseCase.execute();
                        view.showAverageProgress(average);
                    }
                    case "5" -> {
                        Optional<Student> topStudent = relatorioAlunoComMaisMatriculasUseCase.execute();
                        view.showTopEnrolledStudent(topStudent);
                    }
                    case "0" -> inReports = false;
                    default -> view.showError("Opcao de relatorio invalida.");
                }
            } catch (BusinessException | IllegalArgumentException e) {
                view.showError(e.getMessage());
            }
        }
    }

    private void handleReportCoursesByLevel() {
        view.showPrompt("Informe o nivel (BEGINNER, INTERMEDIATE ou ADVANCED): ");
        String levelInput = readLine();
        if (levelInput == null) {
            return;
        }
        DifficultyLevel level;
        try {
            level = DifficultyLevel.valueOf(levelInput.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            view.showError("Nivel invalido. Use BEGINNER, INTERMEDIATE ou ADVANCED.");
            return;
        }

        List<Course> courses = relatorioCursosPorNivelUseCase.execute(level);
        view.showCourses("CURSOS DO NIVEL " + level + " (ORDENADOS POR TITULO)", courses);
    }

    private void runExportLoop() {
        boolean inExport = true;
        while (inExport) {
            view.showExportMenu();
            String option = readLine();
            if (option == null) {
                break;
            }
            try {
                switch (option) {
                    case "1" -> exportData(listarTodosCursosUseCase.execute(), Course.class);
                    case "2" -> exportData(listarAlunosUseCase.execute(), Student.class);
                    case "3" -> exportData(listarTodasMatriculasUseCase.execute(), Enrollment.class);
                    case "0" -> inExport = false;
                    default -> view.showError("Opcao de exportacao invalida.");
                }
            } catch (BusinessException | IllegalArgumentException e) {
                view.showError(e.getMessage());
            }
        }
    }

    private <T> void exportData(List<T> data, Class<T> clazz) {
        List<String> availableFields = csvExporter.getAvailableFields(clazz);
        view.showAvailableColumns(availableFields);
        view.showPrompt("Informe as colunas desejadas separadas por virgula (ex: "
                + String.join(",", availableFields.subList(0, Math.min(2, availableFields.size()))) + "): ");
        String columnsInput = readLine();
        if (columnsInput == null) {
            return;
        }

        List<String> selectedColumns = Arrays.stream(columnsInput.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();

        String csv = csvExporter.export(data, selectedColumns);
        view.showCsvOutput(csv);
    }

    private String readLine() {
        if (!scanner.hasNextLine()) {
            return null;
        }
        return scanner.nextLine().trim();
    }
}
