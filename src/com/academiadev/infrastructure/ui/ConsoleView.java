package com.academiadev.infrastructure.ui;

import com.academiadev.domain.entities.Course;
import com.academiadev.domain.entities.Enrollment;
import com.academiadev.domain.entities.Student;
import com.academiadev.domain.entities.SubscriptionPlan;
import com.academiadev.domain.entities.SupportTicket;
import com.academiadev.domain.entities.User;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class ConsoleView {

    public void showWelcome() {
        System.out.println("==========================================");
        System.out.println("       ACADEMIA DEV - PLATAFORMA CLI      ");
        System.out.println("==========================================");
    }

    public void showLoginMenu() {
        System.out.println();
        System.out.println("--- ACESSO AO SISTEMA ---");
        System.out.println("1 - Entrar com email");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opcao: ");
    }

    public void showAdminMenu(User admin) {
        System.out.println();
        System.out.println("==========================================");
        System.out.println("MENU ADMINISTRADOR | " + admin.getName() + " (" + admin.getEmail() + ")");
        System.out.println("==========================================");
        System.out.println("1 - Consultar catalogo de cursos ativos");
        System.out.println("2 - Gerenciar status de cursos (Ativar/Inativar)");
        System.out.println("3 - Gerenciar planos de assinatura de alunos");
        System.out.println("4 - Abrir ticket de suporte");
        System.out.println("5 - Atender proximo ticket de suporte (FIFO)");
        System.out.println("6 - Gerar relatorios e analises");
        System.out.println("7 - Exportar dados para CSV");
        System.out.println("0 - Logout");
        System.out.print("Escolha uma opcao: ");
    }

    public void showStudentMenu(Student student) {
        System.out.println();
        System.out.println("==========================================");
        System.out.println("MENU ALUNO | " + student.getName()
                + " (" + student.getEmail() + ") | Plano: " + student.getSubscriptionPlan().getName());
        System.out.println("==========================================");
        System.out.println("1 - Consultar catalogo de cursos ativos");
        System.out.println("2 - Matricular-se em um curso");
        System.out.println("3 - Consultar minhas matriculas e progresso");
        System.out.println("4 - Atualizar progresso em um curso");
        System.out.println("5 - Cancelar matricula");
        System.out.println("6 - Abrir ticket de suporte");
        System.out.println("0 - Logout");
        System.out.print("Escolha uma opcao: ");
    }

    public void showReportsMenu() {
        System.out.println();
        System.out.println("--- RELATORIOS E ANALISES (Stream API) ---");
        System.out.println("1 - Cursos por nivel de dificuldade (ordenados por titulo)");
        System.out.println("2 - Instrutores unicos de cursos ativos");
        System.out.println("3 - Alunos agrupados por plano de assinatura");
        System.out.println("4 - Media geral de progresso das matriculas");
        System.out.println("5 - Aluno com maior numero de matriculas ativas");
        System.out.println("0 - Voltar");
        System.out.print("Escolha um relatorio: ");
    }

    public void showExportMenu() {
        System.out.println();
        System.out.println("--- EXPORTACAO DE DADOS PARA CSV ---");
        System.out.println("1 - Exportar Cursos");
        System.out.println("2 - Exportar Alunos");
        System.out.println("3 - Exportar Matriculas");
        System.out.println("0 - Voltar");
        System.out.print("Escolha o conjunto de dados: ");
    }

    public void showPrompt(String message) {
        System.out.print(message);
    }

    public void showInfo(String message) {
        System.out.println("[INFO] " + message);
    }

    public void showSuccess(String message) {
        System.out.println("[SUCESSO] " + message);
    }

    public void showError(String message) {
        System.out.println("[ERRO] " + message);
    }

    public void showCourses(String header, List<Course> courses) {
        System.out.println();
        System.out.println("--- " + header + " ---");
        if (courses.isEmpty()) {
            System.out.println("Nenhum curso encontrado.");
            return;
        }
        for (Course course : courses) {
            System.out.printf(
                    "- %s | Nivel: %s | Status: %s | Carga: %dh | Instrutor: %s | Descricao: %s%n",
                    course.getTitle(),
                    course.getDifficultyLevel(),
                    course.getStatus(),
                    course.getDurationInHours(),
                    course.getInstructorName(),
                    course.getDescription());
        }
    }

    public void showStudents(String header, List<Student> students) {
        System.out.println();
        System.out.println("--- " + header + " ---");
        if (students.isEmpty()) {
            System.out.println("Nenhum aluno encontrado.");
            return;
        }
        for (Student student : students) {
            System.out.printf(
                    "- %s | Email: %s | Plano: %s%n",
                    student.getName(),
                    student.getEmail(),
                    student.getSubscriptionPlan().getName());
        }
    }

    public void showEnrollments(List<Enrollment> enrollments) {
        System.out.println();
        System.out.println("--- MINHAS MATRICULAS ---");
        if (enrollments.isEmpty()) {
            System.out.println("Voce nao possui matriculas ativas.");
            return;
        }
        for (Enrollment enrollment : enrollments) {
            System.out.printf(Locale.US,
                    "- Curso: %s (%s) | Progresso: %.1f%%%n",
                    enrollment.getCourse().getTitle(),
                    enrollment.getCourse().getStatus(),
                    enrollment.getProgress());
        }
    }

    public void showTicket(String header, SupportTicket ticket) {
        System.out.println();
        System.out.println("--- " + header + " ---");
        System.out.println("Titulo: " + ticket.getTitle());
        System.out.println("Autor: " + ticket.getAuthorEmail());
        System.out.println("Mensagem: " + ticket.getMessage());
    }

    public void showUniqueInstructors(Set<String> instructors) {
        System.out.println();
        System.out.println("--- INSTRUTORES UNICOS DE CURSOS ATIVOS ---");
        if (instructors.isEmpty()) {
            System.out.println("Nenhum instrutor com curso ativo encontrado.");
            return;
        }
        for (String instructor : instructors) {
            System.out.println("- " + instructor);
        }
    }

    public void showStudentsGroupedByPlan(Map<SubscriptionPlan, List<Student>> grouped) {
        System.out.println();
        System.out.println("--- ALUNOS AGRUPADOS POR PLANO ---");
        if (grouped.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }
        for (Map.Entry<SubscriptionPlan, List<Student>> entry : grouped.entrySet()) {
            System.out.println("Plano: " + entry.getKey().getName() + " (" + entry.getValue().size() + ")");
            for (Student student : entry.getValue()) {
                System.out.println("  - " + student.getName() + " (" + student.getEmail() + ")");
            }
        }
    }

    public void showAverageProgress(double average) {
        System.out.println();
        System.out.printf(Locale.US, "Media geral de progresso das matriculas: %.2f%%%n", average);
    }

    public void showTopEnrolledStudent(Optional<Student> studentOpt) {
        System.out.println();
        if (studentOpt.isEmpty()) {
            System.out.println("Nao ha matriculas registradas para identificar o aluno destaque.");
            return;
        }
        Student student = studentOpt.get();
        System.out.println("Aluno com maior numero de matriculas ativas: "
                + student.getName() + " (" + student.getEmail()
                + ") - Plano: " + student.getSubscriptionPlan().getName());
    }

    public void showAvailableColumns(List<String> fields) {
        System.out.println("Colunas disponiveis: " + String.join(", ", fields));
    }

    public void showCsvOutput(String csv) {
        System.out.println();
        System.out.println("--- RESULTADO CSV ---");
        System.out.print(csv);
        System.out.println("---------------------");
    }
}
