package be.kdg.prog6.project.common.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQTopology {

    public static final String KDG_EXCHANGE = "kdg.events";

    public static final String ORDER_PICKED_UP_QUEUE = "order.picked-up";
    public static final String ORDER_DELIVERED_QUEUE = "order.delivered";
    public static final String ORDER_LOCATION_QUEUE = "order.location";

    @Bean
    TopicExchange kdgExchange() {
        return ExchangeBuilder
                .topicExchange(KDG_EXCHANGE)
                .durable(true)
                .build();
    }

    @Bean
    Queue orderPickedUpQueue() {
        return QueueBuilder
                .durable(ORDER_PICKED_UP_QUEUE)
                .build();
    }

    @Bean
    Queue orderDeliveredQueue() {
        return QueueBuilder
                .durable(ORDER_DELIVERED_QUEUE)
                .build();
    }

    @Bean
    Queue orderLocationQueue() {
        return QueueBuilder
                .durable(ORDER_LOCATION_QUEUE)
                .build();
    }

    @Bean
    Binding bindOrderPickedUpToKdgExchange() {
        return BindingBuilder
                .bind(orderPickedUpQueue())
                .to(kdgExchange())
                .with("delivery.*.order.pickedup.v1");
    }

    @Bean
    Binding bindOrderDeliveredToKdgExchange() {
        return BindingBuilder
                .bind(orderDeliveredQueue())
                .to(kdgExchange())
                .with("delivery.*.order.delivered.v1");
    }

    @Bean
    Binding bindOrderLocationToKdgExchange() {
        return BindingBuilder
                .bind(orderLocationQueue())
                .to(kdgExchange())
                .with("delivery.*.order.location.v1");
    }
}