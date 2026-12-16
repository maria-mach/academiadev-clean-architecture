package com.academiadev.application.usecases;

import com.academiadev.application.repositories.SupportTicketQueue;
import com.academiadev.domain.entities.SupportTicket;
import com.academiadev.domain.entities.User;
import com.academiadev.domain.exceptions.BusinessException;

public class AtenderTicketUseCase {

    private final SupportTicketQueue ticketQueue;

    public AtenderTicketUseCase(SupportTicketQueue ticketQueue) {
        this.ticketQueue = ticketQueue;
    }

    public SupportTicket execute(User requester) {
        if (requester == null || !requester.isAdmin()) {
            throw new BusinessException("Apenas administradores podem atender tickets de suporte.");
        }
        return ticketQueue.nextTicket()
                .orElseThrow(() -> new BusinessException("Nao ha tickets pendentes na fila de suporte."));
    }
}
