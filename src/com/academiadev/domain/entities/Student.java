package com.academiadev.domain.entities;

import com.academiadev.domain.exceptions.BusinessException;

public class Student extends User {

    private SubscriptionPlan subscriptionPlan;

    public Student(String name, String email, SubscriptionPlan subscriptionPlan) {
        super(name, email);
        if (subscriptionPlan == null) {
            throw new BusinessException("O plano de assinatura e obrigatorio.");
        }
        this.subscriptionPlan = subscriptionPlan;
    }

    public SubscriptionPlan getSubscriptionPlan() {
        return subscriptionPlan;
    }

    public void changeSubscriptionPlan(SubscriptionPlan newPlan) {
        if (newPlan == null) {
            throw new BusinessException("O novo plano de assinatura e obrigatorio.");
        }
        this.subscriptionPlan = newPlan;
    }

    public boolean canEnroll(int currentActiveEnrollments) {
        return subscriptionPlan.canEnroll(currentActiveEnrollments);
    }

    @Override
    public boolean isAdmin() {
        return false;
    }
}
