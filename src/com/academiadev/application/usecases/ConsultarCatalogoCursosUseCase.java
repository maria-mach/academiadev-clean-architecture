package com.academiadev.application.usecases;

import com.academiadev.application.repositories.CourseRepository;
import com.academiadev.domain.entities.Course;

import java.util.Comparator;
import java.util.List;

public class ConsultarCatalogoCursosUseCase {

    private final CourseRepository courseRepository;

    public ConsultarCatalogoCursosUseCase(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> execute() {
        return courseRepository.findAll().stream()
                .filter(Course::isActive)
                .sorted(Comparator.comparing(Course::getTitle, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }
}
