package com.academiadev.application.usecases;

import com.academiadev.application.repositories.UserRepository;
import com.academiadev.domain.entities.Student;

import java.util.Comparator;
import java.util.List;

public class ListarAlunosUseCase {

    private final UserRepository userRepository;

    public ListarAlunosUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<Student> execute() {
        return userRepository.findAll().stream()
                .filter(Student.class::isInstance)
                .map(Student.class::cast)
                .sorted(Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }
}
