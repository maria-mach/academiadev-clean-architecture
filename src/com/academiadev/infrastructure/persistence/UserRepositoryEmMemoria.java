package com.academiadev.infrastructure.persistence;

import com.academiadev.application.repositories.UserRepository;
import com.academiadev.domain.entities.User;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class UserRepositoryEmMemoria implements UserRepository {

    private final Map<String, User> usersByEmail = new LinkedHashMap<>();

    @Override
    public void save(User user) {
        usersByEmail.put(normalizeKey(user.getEmail()), user);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        if (email == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(usersByEmail.get(normalizeKey(email)));
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(usersByEmail.values());
    }

    private String normalizeKey(String email) {
        return email.trim().toLowerCase();
    }
}
