package com.academiadev.application.usecases;

import com.academiadev.application.repositories.CourseRepository;
import com.academiadev.domain.entities.Course;
import com.academiadev.domain.enums.DifficultyLevel;
import com.academiadev.domain.exceptions.BusinessException;

import java.util.Comparator;
import java.util.List;

public class GerarRelatorioCursosPorNivelUseCase {

    private final CourseRepository courseRepository;

    public GerarRelatorioCursosPorNivelUseCase(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> execute(DifficultyLevel level) {
        if (level == null) {
            throw new BusinessException("Informe um nivel de dificuldade valido.");
        }
        return courseRepository.findAll().stream()
                .filter(course -> course.getDifficultyLevel() == level)
                .sorted(Comparator.comparing(Course::getTitle, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }
}
