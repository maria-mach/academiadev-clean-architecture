package com.academiadev.application.usecases;

import com.academiadev.application.repositories.EnrollmentRepository;
import com.academiadev.domain.entities.Enrollment;
import com.academiadev.domain.entities.Student;

import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class GerarRelatorioAlunoComMaisMatriculasUseCase {

    private final EnrollmentRepository enrollmentRepository;

    public GerarRelatorioAlunoComMaisMatriculasUseCase(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public Optional<Student> execute() {
        return enrollmentRepository.findAll().stream()
                .collect(Collectors.groupingBy(Enrollment::getStudent, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }
}
