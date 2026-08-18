package be.kdg.prog6.project.ordermanagement.adapter.out;

import be.kdg.prog6.project.ordermanagement.domain.Order;
import be.kdg.prog6.project.ordermanagement.domain.OrderItem;
import be.kdg.prog6.project.ordermanagement.port.out.SendOrderConfirmationEmailPort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class EmailAdapter implements SendOrderConfirmationEmailPort {

    private final JavaMailSender mailSender;

    @Value("${app.email.from}")
    private String fromEmail;

    @Value("${app.frontend.url}")
    private String frontendUrl;

    public EmailAdapter(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void sendOrderConfirmationEmail(Order order) {

        String customerEmail = order.getCustomer().email();

        String orderId = order.getOrderId().id().toString();

        String trackingUrl = frontendUrl + "/customer/ordertracking/" + orderId;

        StringBuilder emailBody = new StringBuilder();

        emailBody.append("Hi ")
                .append(order.getCustomer().name())
                .append(",\n\n");

        emailBody.append("Thank you for your order!\n\n");

        emailBody.append("Your order has been successfully placed.\n\n");

        emailBody.append("Order #")
                .append(orderId.substring(orderId.length() - 7))
                .append("\n\n");

        emailBody.append("ORDER DETAILS\n");
        emailBody.append("-------------------------\n");

        for (OrderItem item : order.getItems()) {

            emailBody.append(item.getDishName())
                    .append(" x ")
                    .append(item.getQuantity())
                    .append(" - €")
                    .append(item.getTotalPrice().amount())
                    .append("\n");
        }

        emailBody.append("-------------------------\n");

        emailBody.append("Total: €")
                .append(order.getTotalAmount().amount())
                .append("\n\n");

        emailBody.append("DELIVERY ADDRESS\n");
        emailBody.append("-------------------------\n");

        emailBody.append(order.getDeliveryAddress().street())
                .append(" ")
                .append(order.getDeliveryAddress().number())
                .append("\n");

        emailBody.append(order.getDeliveryAddress().postalCode())
                .append(" ")
                .append(order.getDeliveryAddress().city())
                .append("\n");

        emailBody.append(order.getDeliveryAddress().country())
                .append("\n\n");

        emailBody.append("Your order is now waiting for the restaurant to accept it.\n\n");

        emailBody.append("Track your order here:\n");
        emailBody.append(trackingUrl)
                .append("\n\n");

        emailBody.append("You can use the tracking page to follow your order from placement until delivery.\n\n");

        emailBody.append("Thank you for ordering with us!");

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom(fromEmail);
        message.setTo(customerEmail);
        message.setSubject("Your order #" +
                orderId.substring(orderId.length() - 7) +
                " has been placed!");
        message.setText(emailBody.toString());

        mailSender.send(message);
    }
}