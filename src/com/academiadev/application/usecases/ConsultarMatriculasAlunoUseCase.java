package com.academiadev.application.usecases;

import com.academiadev.application.repositories.EnrollmentRepository;
import com.academiadev.domain.entities.Enrollment;
import com.academiadev.domain.entities.Student;
import com.academiadev.domain.exceptions.EnrollmentException;

import java.util.List;

public class ConsultarMatriculasAlunoUseCase {

    private final EnrollmentRepository enrollmentRepository;

    public ConsultarMatriculasAlunoUseCase(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public List<Enrollment> execute(Student student) {
        if (student == null) {
            throw new EnrollmentException("Aluno invalido.");
        }
        return enrollmentRepository.findByStudent(student);
    }
}
