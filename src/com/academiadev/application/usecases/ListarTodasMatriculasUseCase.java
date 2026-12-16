package com.academiadev.application.usecases;

import com.academiadev.application.repositories.EnrollmentRepository;
import com.academiadev.domain.entities.Enrollment;

import java.util.List;

public class ListarTodasMatriculasUseCase {

    private final EnrollmentRepository enrollmentRepository;

    public ListarTodasMatriculasUseCase(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public List<Enrollment> execute() {
        return List.copyOf(enrollmentRepository.findAll());
    }
}
