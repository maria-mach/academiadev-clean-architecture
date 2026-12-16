package com.academiadev.infrastructure.persistence;

import com.academiadev.application.repositories.CourseRepository;
import com.academiadev.domain.entities.Course;
import com.academiadev.domain.enums.DifficultyLevel;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class CourseRepositoryEmMemoria implements CourseRepository {

    private final Map<String, Course> coursesByTitle = new LinkedHashMap<>();

    @Override
    public void save(Course course) {
        coursesByTitle.put(normalizeKey(course.getTitle()), course);
    }

    @Override
    public Optional<Course> findByTitle(String title) {
        if (title == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(coursesByTitle.get(normalizeKey(title)));
    }

    @Override
    public List<Course> findAll() {
        return new ArrayList<>(coursesByTitle.values());
    }

    @Override
    public List<Course> findByDifficultyLevel(DifficultyLevel level) {
        return coursesByTitle.values().stream()
                .filter(course -> course.getDifficultyLevel() == level)
                .toList();
    }

    private String normalizeKey(String title) {
        return title.trim().toLowerCase();
    }
}
