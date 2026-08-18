package be.kdg.prog6.project.ordermanagement.adapter.in.response;

public record PaymentSessionStripeDTO(
        String orderId,
        String sessionId,
        String checkoutUrl
) {
}
