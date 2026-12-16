package com.academiadev.infrastructure.persistence;

import com.academiadev.application.repositories.EnrollmentRepository;
import com.academiadev.domain.entities.Course;
import com.academiadev.domain.entities.Enrollment;
import com.academiadev.domain.entities.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EnrollmentRepositoryEmMemoria implements EnrollmentRepository {

    private final List<Enrollment> enrollments = new ArrayList<>();

    @Override
    public void save(Enrollment enrollment) {
        int index = enrollments.indexOf(enrollment);
        if (index >= 0) {
            enrollments.set(index, enrollment);
        } else {
            enrollments.add(enrollment);
        }
    }

    @Override
    public void delete(Enrollment enrollment) {
        enrollments.remove(enrollment);
    }

    @Override
    public List<Enrollment> findAll() {
        return new ArrayList<>(enrollments);
    }

    @Override
    public List<Enrollment> findByStudent(Student student) {
        return enrollments.stream()
                .filter(enrollment -> enrollment.getStudent().equals(student))
                .toList();
    }

    @Override
    public Optional<Enrollment> findByStudentAndCourse(Student student, Course course) {
        return enrollments.stream()
                .filter(enrollment -> enrollment.getStudent().equals(student)
                        && enrollment.getCourse().equals(course))
                .findFirst();
    }

    @Override
    public int countActiveByStudent(Student student) {
        return (int) enrollments.stream()
                .filter(enrollment -> enrollment.getStudent().equals(student))
                .count();
    }
}
