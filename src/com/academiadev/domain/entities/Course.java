package com.academiadev.domain.entities;

import com.academiadev.domain.enums.CourseStatus;
import com.academiadev.domain.enums.DifficultyLevel;
import com.academiadev.domain.exceptions.BusinessException;

import java.util.Objects;

public class Course {

    private final String title;
    private final String description;
    private final String instructorName;
    private final int durationInHours;
    private final DifficultyLevel difficultyLevel;
    private CourseStatus status;

    public Course(
            String title,
            String description,
            String instructorName,
            int durationInHours,
            DifficultyLevel difficultyLevel,
            CourseStatus status) {
        if (title == null || title.isBlank()) {
            throw new BusinessException("O titulo do curso e obrigatorio.");
        }
        if (description == null || description.isBlank()) {
            throw new BusinessException("A descricao do curso e obrigatoria.");
        }
        if (instructorName == null || instructorName.isBlank()) {
            throw new BusinessException("O nome do instrutor e obrigatorio.");
        }
        if (durationInHours <= 0) {
            throw new BusinessException("A carga horaria deve ser maior que zero.");
        }
        if (difficultyLevel == null) {
            throw new BusinessException("O nivel de dificuldade e obrigatorio.");
        }
        if (status == null) {
            throw new BusinessException("O status do curso e obrigatorio.");
        }
        this.title = title.trim();
        this.description = description.trim();
        this.instructorName = instructorName.trim();
        this.durationInHours = durationInHours;
        this.difficultyLevel = difficultyLevel;
        this.status = status;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public int getDurationInHours() {
        return durationInHours;
    }

    public DifficultyLevel getDifficultyLevel() {
        return difficultyLevel;
    }

    public CourseStatus getStatus() {
        return status;
    }

    public boolean isActive() {
        return this.status == CourseStatus.ACTIVE;
    }

    public void activate() {
        this.status = CourseStatus.ACTIVE;
    }

    public void deactivate() {
        this.status = CourseStatus.INACTIVE;
    }

    public void changeStatus(CourseStatus newStatus) {
        if (newStatus == null) {
            throw new BusinessException("O novo status do curso e obrigatorio.");
        }
        this.status = newStatus;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Course other)) {
            return false;
        }
        return title.equalsIgnoreCase(other.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title.toLowerCase());
    }

    @Override
    public String toString() {
        return title;
    }
}
