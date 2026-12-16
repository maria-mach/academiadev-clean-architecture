package com.academiadev.domain.entities;

import com.academiadev.domain.exceptions.BusinessException;
import com.academiadev.domain.exceptions.EnrollmentException;

import java.util.Objects;

public class Enrollment {

    private final Student student;
    private final Course course;
    private double progress;

    public Enrollment(Student student, Course course) {
        if (student == null) {
            throw new EnrollmentException("O aluno e obrigatorio para realizar a matricula.");
        }
        if (course == null) {
            throw new EnrollmentException("O curso e obrigatorio para realizar a matricula.");
        }
        this.student = student;
        this.course = course;
        this.progress = 0.0;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public double getProgress() {
        return progress;
    }

    public void updateProgress(double newProgress) {
        if (Double.isNaN(newProgress) || newProgress < 0.0 || newProgress > 100.0) {
            throw new BusinessException("O progresso deve estar entre 0 e 100.");
        }
        this.progress = newProgress;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Enrollment other)) {
            return false;
        }
        return Objects.equals(student, other.student) && Objects.equals(course, other.course);
    }

    @Override
    public int hashCode() {
        return Objects.hash(student, course);
    }
}
