package be.kdg.prog6.project.paymentmanagement.adapter.in;

import be.kdg.prog6.project.ordermanagement.port.out.LoadOrderPort;
import be.kdg.prog6.project.ordermanagement.port.out.SaveOrderPort;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/webhooks/stripe")
public class StripeController {

    private static final Logger logger = LoggerFactory.getLogger(StripeController.class);

    private final LoadOrderPort loadOrderPort;
    private final List<SaveOrderPort> saveOrderPorts;
    private final ObjectMapper objectMapper;

    public StripeController(LoadOrderPort loadOrderPort,
                                   List<SaveOrderPort> saveOrderPorts,
                                   ObjectMapper objectMapper) {
        this.loadOrderPort = loadOrderPort;
        this.saveOrderPorts = saveOrderPorts;
        this.objectMapper = objectMapper;
    }

    @PostMapping
    public ResponseEntity<String> handleWebhook(@RequestBody String payload) {
        try {
            JsonNode event = objectMapper.readTree(payload);
            String eventType = event.get("type").asText();

            logger.info("Received Stripe webhook event: {}", eventType);

            if ("checkout.session.completed".equals(eventType)) {
                handleCheckoutSessionCompleted(event);
            }

            return ResponseEntity.ok("Success");
        } catch (Exception e) {
            logger.error("Error processing webhook", e);
            return ResponseEntity.badRequest().body("Error processing webhook");
        }
    }

    private void handleCheckoutSessionCompleted(JsonNode event) {
        try {
            JsonNode data = event.get("data").get("object");
            JsonNode metadata = data.get("metadata");

            if (metadata != null && metadata.has("orderId")) {
                String orderIdStr = metadata.get("orderId").asText();
                logger.info("Payment completed for order: {}", orderIdStr);
            }
        } catch (Exception e) {
            logger.error("Error handling checkout session completed", e);
        }
    }
}
