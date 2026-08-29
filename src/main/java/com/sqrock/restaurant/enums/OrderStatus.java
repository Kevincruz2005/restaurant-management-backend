package com.sqrock.restaurant.enums;

public enum OrderStatus {
    PENDING, PREPARING, OUT_FOR_DELIVERY, DELIVERED;

    /**
     * Orders can only move forward in the pipeline:
     * PENDING -> PREPARING -> OUT_FOR_DELIVERY -> DELIVERED
     */
    public boolean canTransitionTo(OrderStatus next) {
        return next.ordinal() == this.ordinal() + 1;
    }
}
