package com.academiadev.application.usecases;

import com.academiadev.application.repositories.CourseRepository;
import com.academiadev.domain.entities.Course;

import java.util.Comparator;
import java.util.List;

public class ListarTodosCursosUseCase {

    private final CourseRepository courseRepository;

    public ListarTodosCursosUseCase(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> execute() {
        return courseRepository.findAll().stream()
                .sorted(Comparator.comparing(Course::getTitle, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }
}
