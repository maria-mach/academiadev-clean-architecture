package com.academiadev.application.usecases;

import com.academiadev.application.repositories.UserRepository;
import com.academiadev.domain.entities.Student;
import com.academiadev.domain.entities.SubscriptionPlan;
import com.academiadev.domain.entities.User;
import com.academiadev.domain.exceptions.BusinessException;

public class AlterarPlanoAlunoUseCase {

    private final UserRepository userRepository;

    public AlterarPlanoAlunoUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Student execute(User requester, String studentEmail, SubscriptionPlan newPlan) {
        if (requester == null || !requester.isAdmin()) {
            throw new BusinessException("Apenas administradores podem alterar planos de alunos.");
        }
        if (studentEmail == null || studentEmail.isBlank()) {
            throw new BusinessException("Informe o email do aluno.");
        }
        User user = userRepository.findByEmail(studentEmail)
                .orElseThrow(() -> new BusinessException("Usuario nao encontrado: " + studentEmail.trim()));
        if (!(user instanceof Student student)) {
            throw new BusinessException("O usuario informado nao e um aluno.");
        }
        student.changeSubscriptionPlan(newPlan);
        userRepository.save(student);
        return student;
    }
}
