package com.academiadev.domain.entities;

public interface SubscriptionPlan {

    String getName();

    boolean canEnroll(int currentActiveEnrollments);
}
