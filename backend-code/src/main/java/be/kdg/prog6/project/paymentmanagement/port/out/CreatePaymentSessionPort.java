package be.kdg.prog6.project.paymentmanagement.port.out;

import be.kdg.prog6.project.ordermanagement.domain.Order;
import be.kdg.prog6.project.paymentmanagement.domain.PaymentSessionStripe;

public interface CreatePaymentSessionPort {
    PaymentSessionStripe createCheckoutSession(Order order);

}
