package be.kdg.prog6.project.paymentmanagement.domain;

import be.kdg.prog6.project.ordermanagement.domain.OrderId;

public record PaymentSessionStripe(
        String sessionId,
        String checkoutUrl,
        OrderId orderId
) {
    public PaymentSessionStripe {
        if (sessionId == null || sessionId.isBlank()) {
            throw new IllegalArgumentException("Session ID cannot be empty");
        }
        if (checkoutUrl == null || checkoutUrl.isBlank()) {
            throw new IllegalArgumentException("Checkout URL cannot be empty");
        }
        if (orderId == null) {
            throw new IllegalArgumentException("Order ID cannot be null");
        }
    }
}