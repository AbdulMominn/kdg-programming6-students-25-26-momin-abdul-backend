package be.kdg.prog6.project.ordermanagement.domain.valueobjects;

public enum OrderState {
    PENDING_DECISION,
    ACCEPTED,
    REJECTED,
    READY_FOR_PICKUP,
    PICKED_UP,
    DELIVERED,
    CANCELLED
}
