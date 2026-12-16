package com.academiadev.application.usecases;

import com.academiadev.application.repositories.CourseRepository;
import com.academiadev.application.repositories.EnrollmentRepository;
import com.academiadev.domain.entities.Course;
import com.academiadev.domain.entities.Enrollment;
import com.academiadev.domain.entities.Student;
import com.academiadev.domain.exceptions.EnrollmentException;

public class CancelarMatriculaUseCase {

    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;

    public CancelarMatriculaUseCase(
            CourseRepository courseRepository,
            EnrollmentRepository enrollmentRepository) {
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public void execute(Student student, String courseTitle) {
        if (student == null) {
            throw new EnrollmentException("Aluno invalido.");
        }
        if (courseTitle == null || courseTitle.isBlank()) {
            throw new EnrollmentException("Informe o titulo do curso.");
        }

        Course course = courseRepository.findByTitle(courseTitle)
                .orElseThrow(() -> new EnrollmentException("Curso nao encontrado: " + courseTitle.trim()));

        Enrollment enrollment = enrollmentRepository.findByStudentAndCourse(student, course)
                .orElseThrow(() -> new EnrollmentException(
                        "Voce nao esta matriculado no curso: " + course.getTitle()));

        enrollmentRepository.delete(enrollment);
    }
}
