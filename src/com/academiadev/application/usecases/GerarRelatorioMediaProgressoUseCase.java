package com.academiadev.application.usecases;

import com.academiadev.application.repositories.EnrollmentRepository;
import com.academiadev.domain.entities.Enrollment;

public class GerarRelatorioMediaProgressoUseCase {

    private final EnrollmentRepository enrollmentRepository;

    public GerarRelatorioMediaProgressoUseCase(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public double execute() {
        return enrollmentRepository.findAll().stream()
                .mapToDouble(Enrollment::getProgress)
                .average()
                .orElse(0.0);
    }
}
