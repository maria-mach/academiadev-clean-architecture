package com.academiadev.application.usecases;

import com.academiadev.application.repositories.CourseRepository;
import com.academiadev.domain.entities.Course;
import com.academiadev.domain.entities.User;
import com.academiadev.domain.enums.CourseStatus;
import com.academiadev.domain.exceptions.BusinessException;

public class AlterarStatusCursoUseCase {

    private final CourseRepository courseRepository;

    public AlterarStatusCursoUseCase(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course execute(User requester, String courseTitle, CourseStatus newStatus) {
        if (requester == null || !requester.isAdmin()) {
            throw new BusinessException("Apenas administradores podem alterar o status de cursos.");
        }
        if (courseTitle == null || courseTitle.isBlank()) {
            throw new BusinessException("Informe o titulo do curso.");
        }
        Course course = courseRepository.findByTitle(courseTitle)
                .orElseThrow(() -> new BusinessException("Curso nao encontrado: " + courseTitle.trim()));
        course.changeStatus(newStatus);
        courseRepository.save(course);
        return course;
    }
}
