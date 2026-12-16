package com.academiadev.application.usecases;

import com.academiadev.application.repositories.CourseRepository;
import com.academiadev.application.repositories.EnrollmentRepository;
import com.academiadev.domain.entities.Course;
import com.academiadev.domain.entities.Enrollment;
import com.academiadev.domain.entities.Student;
import com.academiadev.domain.exceptions.EnrollmentException;

public class MatricularAlunoUseCase {

    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;

    public MatricularAlunoUseCase(
            CourseRepository courseRepository,
            EnrollmentRepository enrollmentRepository) {
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public Enrollment execute(Student student, String courseTitle) {
        if (student == null) {
            throw new EnrollmentException("Apenas alunos autenticados podem realizar matriculas.");
        }
        if (courseTitle == null || courseTitle.isBlank()) {
            throw new EnrollmentException("Informe o titulo do curso para matricula.");
        }

        Course course = courseRepository.findByTitle(courseTitle)
                .orElseThrow(() -> new EnrollmentException("Curso nao encontrado: " + courseTitle.trim()));

        if (!course.isActive()) {
            throw new EnrollmentException(
                    "Nao e possivel matricular-se em um curso inativo: " + course.getTitle());
        }

        if (enrollmentRepository.findByStudentAndCourse(student, course).isPresent()) {
            throw new EnrollmentException(
                    "Voce ja esta matriculado no curso: " + course.getTitle());
        }

        int activeEnrollments = enrollmentRepository.countActiveByStudent(student);
        if (!student.canEnroll(activeEnrollments)) {
            throw new EnrollmentException(
                    "Limite de matriculas ativas atingido para o plano "
                            + student.getSubscriptionPlan().getName()
                            + ". Cancele um curso ou migre para o PremiumPlan.");
        }

        Enrollment enrollment = new Enrollment(student, course);
        enrollmentRepository.save(enrollment);
        return enrollment;
    }
}
