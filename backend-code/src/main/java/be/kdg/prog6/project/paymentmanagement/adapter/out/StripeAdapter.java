package be.kdg.prog6.project.paymentmanagement.adapter.out;

import be.kdg.prog6.project.ordermanagement.domain.Order;
import be.kdg.prog6.project.ordermanagement.domain.OrderItem;
import be.kdg.prog6.project.paymentmanagement.domain.PaymentSessionStripe;
import be.kdg.prog6.project.paymentmanagement.port.out.CreatePaymentSessionPort;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class StripeAdapter implements CreatePaymentSessionPort {

    private static final Logger logger = LoggerFactory.getLogger(StripeAdapter.class);

    @Value("${stripe.api.key}")
    private String stripeApiKey;

    @Value("${stripe.success.url}")
    private String successUrl;

    @Value("${stripe.cancel.url}")
    private String cancelUrl;

    @Override
    public PaymentSessionStripe createCheckoutSession(Order order) {
        Stripe.apiKey = stripeApiKey;

        try {
            List<SessionCreateParams.LineItem> lineItems = new ArrayList<>();

            for (OrderItem item : order.getItems()) {
                lineItems.add(
                        SessionCreateParams.LineItem.builder()
                                .setQuantity((long) item.getQuantity())
                                .setPriceData(
                                        SessionCreateParams.LineItem.PriceData.builder()
                                                .setCurrency("eur")
                                                .setUnitAmount(item.getPriceAtOrder().amount()
                                                        .multiply(java.math.BigDecimal.valueOf(100))
                                                        .longValue())
                                                .setProductData(
                                                        SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                                                .setName(item.getDishName())
                                                                .build())
                                                .build())
                                .build()
                );
            }

            SessionCreateParams params = SessionCreateParams.builder()
                    .setMode(SessionCreateParams.Mode.PAYMENT)
                    .setSuccessUrl(successUrl.replace("{orderId}", order.getOrderId().id().toString()))
                    .setCancelUrl(cancelUrl)
                    .addAllLineItem(lineItems)
                    .putMetadata("orderId", order.getOrderId().id().toString())
                    .putMetadata("restaurantId", order.getRestaurantId().restaurant_id().toString())
                    .setCustomerEmail(order.getCustomer().email())
                    .build();

            Session session = Session.create(params);

            logger.info("Created Stripe Checkout Session {} for order {}",
                    session.getId(), order.getOrderId());

            return new PaymentSessionStripe(
                    session.getId(),
                    session.getUrl(),
                    order.getOrderId()
            );

        } catch (StripeException e) {
            logger.error("Failed to create Stripe Checkout Session for order {}: {}",
                    order.getOrderId(), e.getMessage(), e);
            throw new RuntimeException("Failed to create payment session", e);
        }
    }
}
