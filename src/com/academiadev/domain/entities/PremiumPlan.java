package com.academiadev.domain.entities;

import java.util.Objects;

public class PremiumPlan implements SubscriptionPlan {

    @Override
    public String getName() {
        return "PremiumPlan";
    }

    @Override
    public boolean canEnroll(int currentActiveEnrollments) {
        return true;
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
