package com.academiadev.application.usecases;

import com.academiadev.application.repositories.SupportTicketQueue;
import com.academiadev.domain.entities.SupportTicket;
import com.academiadev.domain.entities.User;
import com.academiadev.domain.exceptions.BusinessException;

public class AbrirTicketUseCase {

    private final SupportTicketQueue ticketQueue;

    public AbrirTicketUseCase(SupportTicketQueue ticketQueue) {
        this.ticketQueue = ticketQueue;
    }

    public SupportTicket execute(User author, String title, String message) {
        if (author == null) {
            throw new BusinessException("E necessario estar autenticado para abrir um ticket.");
        }
        SupportTicket ticket = new SupportTicket(title, message, author.getEmail());
        ticketQueue.addTicket(ticket);
        return ticket;
    }
}
