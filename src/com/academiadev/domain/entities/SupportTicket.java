package com.academiadev.domain.entities;

import com.academiadev.domain.exceptions.BusinessException;

public class SupportTicket {

    private final String title;
    private final String message;
    private final String authorEmail;

    public SupportTicket(String title, String message, String authorEmail) {
        if (title == null || title.isBlank()) {
            throw new BusinessException("O titulo do ticket e obrigatorio.");
        }
        if (message == null || message.isBlank()) {
            throw new BusinessException("A mensagem do ticket e obrigatoria.");
        }
        if (authorEmail == null || authorEmail.isBlank()) {
            throw new BusinessException("O email do autor do ticket e obrigatorio.");
        }
        this.title = title.trim();
        this.message = message.trim();
        this.authorEmail = authorEmail.trim().toLowerCase();
    }

    public String getTitle() {
        return title;
    }

    public String getMessage() {
        return message;
    }

    public String getAuthorEmail() {
        return authorEmail;
    }

    @Override
    public String toString() {
        return "[" + title + "] " + message + " (por " + authorEmail + ")";
    }
}
