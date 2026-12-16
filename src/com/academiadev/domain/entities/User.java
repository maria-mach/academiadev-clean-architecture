package com.academiadev.domain.entities;

import com.academiadev.domain.exceptions.BusinessException;

import java.util.Objects;

public abstract class User {

    private final String name;
    private final String email;

    protected User(String name, String email) {
        if (name == null || name.isBlank()) {
            throw new BusinessException("O nome do usuario e obrigatorio.");
        }
        if (email == null || email.isBlank()) {
            throw new BusinessException("O email do usuario e obrigatorio.");
        }
        this.name = name.trim();
        this.email = email.trim().toLowerCase();
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public abstract boolean isAdmin();

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof User other)) {
            return false;
        }
        return Objects.equals(email, other.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }

    @Override
    public String toString() {
        return name + " <" + email + ">";
    }
}
