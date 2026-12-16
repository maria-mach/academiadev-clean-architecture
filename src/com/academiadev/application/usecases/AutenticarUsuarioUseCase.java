package com.academiadev.application.usecases;

import com.academiadev.application.repositories.UserRepository;
import com.academiadev.domain.entities.User;
import com.academiadev.domain.exceptions.BusinessException;

public class AutenticarUsuarioUseCase {

    private final UserRepository userRepository;

    public AutenticarUsuarioUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User execute(String email) {
        if (email == null || email.isBlank()) {
            throw new BusinessException("Informe um email valido para login.");
        }
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException("Usuario nao encontrado para o email: " + email.trim()));
    }
}
