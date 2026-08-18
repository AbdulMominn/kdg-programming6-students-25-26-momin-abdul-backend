package be.kdg.prog6.project.ordermanagement.port.in.usecases;

import be.kdg.prog6.project.ordermanagement.port.in.command.PlaceOrderCommand;
import be.kdg.prog6.project.paymentmanagement.domain.PaymentSessionStripe;

public interface PlaceOrderUseCase {
    PaymentSessionStripe placeOrder(PlaceOrderCommand command);
}
