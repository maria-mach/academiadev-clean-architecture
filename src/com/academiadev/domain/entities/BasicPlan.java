package com.academiadev.domain.entities;

import java.util.Objects;

public class BasicPlan implements SubscriptionPlan {

    public static final int MAX_ACTIVE_COURSES = 3;

    @Override
    public String getName() {
        return "BasicPlan";
    }

    @Override
    public boolean canEnroll(int currentActiveEnrollments) {
        return currentActiveEnrollments < MAX_ACTIVE_COURSES;
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o != null && getClass() == o.getClass());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName());
    }

    @Override
    public String toString() {
        return getName();
    }
}
