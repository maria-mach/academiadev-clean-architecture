package com.academiadev.application.usecases;

import com.academiadev.application.repositories.CourseRepository;
import com.academiadev.domain.entities.Course;

import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class GerarRelatorioInstrutoresAtivosUseCase {

    private final CourseRepository courseRepository;

    public GerarRelatorioInstrutoresAtivosUseCase(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Set<String> execute() {
        return courseRepository.findAll().stream()
                .filter(Course::isActive)
                .map(Course::getInstructorName)
                .collect(Collectors.toCollection(TreeSet::new));
    }
}
