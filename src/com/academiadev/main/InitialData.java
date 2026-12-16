package com.academiadev.main;

import com.academiadev.application.repositories.CourseRepository;
import com.academiadev.application.repositories.EnrollmentRepository;
import com.academiadev.application.repositories.SupportTicketQueue;
import com.academiadev.application.repositories.UserRepository;
import com.academiadev.domain.entities.Admin;
import com.academiadev.domain.entities.BasicPlan;
import com.academiadev.domain.entities.Course;
import com.academiadev.domain.entities.Enrollment;
import com.academiadev.domain.entities.PremiumPlan;
import com.academiadev.domain.entities.Student;
import com.academiadev.domain.entities.SupportTicket;
import com.academiadev.domain.enums.CourseStatus;
import com.academiadev.domain.enums.DifficultyLevel;

public final class InitialData {

    private InitialData() {
    }

    public static void populate(
            CourseRepository courseRepository,
            UserRepository userRepository,
            EnrollmentRepository enrollmentRepository,
            SupportTicketQueue supportTicketQueue) {

        Course javaFundamentos = new Course(
                "Java Fundamentos",
                "Sintaxe, POO e boas praticas em Java 17",
                "Carlos Mendes",
                40,
                DifficultyLevel.BEGINNER,
                CourseStatus.ACTIVE);

        Course estruturasDados = new Course(
                "Estruturas de Dados em Java",
                "Listas, Maps, Sets, Filas e algoritmos essenciais",
                "Carlos Mendes",
                50,
                DifficultyLevel.INTERMEDIATE,
                CourseStatus.ACTIVE);

        Course streamsJava = new Course(
                "Programacao Funcional com Streams",
                "Lambdas, Optional, Collectors e pipelines funcionais",
                "Fernanda Lima",
                25,
                DifficultyLevel.INTERMEDIATE,
                CourseStatus.ACTIVE);

        Course cleanArch = new Course(
                "Clean Architecture na Pratica",
                "Arquitetura limpa, Regra da Dependencia e inversao de controle",
                "Otavio Lemos",
                30,
                DifficultyLevel.ADVANCED,
                CourseStatus.ACTIVE);

        Course legadoInativo = new Course(
                "Arquitetura Legada Monolitica",
                "Curso descontinuado sobre manutencao de sistemas legados",
                "Roberto Dias",
                20,
                DifficultyLevel.ADVANCED,
                CourseStatus.INACTIVE);

        courseRepository.save(javaFundamentos);
        courseRepository.save(estruturasDados);
        courseRepository.save(streamsJava);
        courseRepository.save(cleanArch);
        courseRepository.save(legadoInativo);

        Admin admin = new Admin("Ana Administradora", "admin@academiadev.com");
        Student maria = new Student("Maria Eduarda", "maria@academiadev.com", new BasicPlan());
        Student joao = new Student("Joao Souza", "joao@academiadev.com", new BasicPlan());
        Student halan = new Student("Halan William", "halan@academiadev.com", new PremiumPlan());

        userRepository.save(admin);
        userRepository.save(maria);
        userRepository.save(joao);
        userRepository.save(halan);

        Enrollment mariaJava = new Enrollment(maria, javaFundamentos);
        mariaJava.updateProgress(60.0);
        Enrollment mariaEstruturas = new Enrollment(maria, estruturasDados);
        mariaEstruturas.updateProgress(20.0);

        Enrollment halanJava = new Enrollment(halan, javaFundamentos);
        halanJava.updateProgress(100.0);
        Enrollment halanCleanArch = new Enrollment(halan, cleanArch);
        halanCleanArch.updateProgress(80.0);
        Enrollment halanStreams = new Enrollment(halan, streamsJava);
        halanStreams.updateProgress(40.0);

        enrollmentRepository.save(mariaJava);
        enrollmentRepository.save(mariaEstruturas);
        enrollmentRepository.save(halanJava);
        enrollmentRepository.save(halanCleanArch);
        enrollmentRepository.save(halanStreams);

        supportTicketQueue.addTicket(new SupportTicket(
                "Duvida sobre plano Basic",
                "Qual e o limite de cursos ativos no plano basico?",
                maria.getEmail()));

        supportTicketQueue.addTicket(new SupportTicket(
                "Certificado de conclusao",
                "Como emitir o certificado apos atingir 100% de progresso?",
                halan.getEmail()));
    }
}
