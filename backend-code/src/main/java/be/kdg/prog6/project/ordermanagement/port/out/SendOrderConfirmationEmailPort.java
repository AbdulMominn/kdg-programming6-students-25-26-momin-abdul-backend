package be.kdg.prog6.project.ordermanagement.port.out;

import be.kdg.prog6.project.ordermanagement.domain.Order;

public interface SendOrderConfirmationEmailPort {

    void sendOrderConfirmationEmail(Order order);
}