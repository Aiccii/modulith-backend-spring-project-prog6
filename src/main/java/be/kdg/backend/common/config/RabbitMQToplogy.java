package be.kdg.backend.common.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQToplogy {

    public static final String RESTAURANT_EXCHANGE = "restaurant.exchange";

    public static final String ORDER_ACCEPTED_QUEUE = "order.accepted";
    public static final String ORDER_REJECTED_QUEUE = "order.rejected";
    public static final String ORDER_READY_QUEUE = "order.ready";
    public static final String DELIVERY_EVENTS_QUEUE = "delivery.events"; // picked-up, delivered, courier-location

    public static final String SCHEDULED_TASKS_QUEUE = "scheduled.tasks"; // for delayed/scheduled tasks if you prefer TTL / DLX
    public static final String ORDER_AUTO_DECLINE_QUEUE = "order.auto-decline";

    @Bean
    TopicExchange restaurantExchange() {
        return ExchangeBuilder
                .topicExchange(RESTAURANT_EXCHANGE)
                .durable(true)
                .build();
    }

    @Bean
    Queue orderAcceptedQueue() {
        return QueueBuilder.durable(ORDER_ACCEPTED_QUEUE).build();
    }

    @Bean
    Queue orderRejectedQueue() {
        return QueueBuilder.durable(ORDER_REJECTED_QUEUE).build();
    }

    @Bean
    Queue orderReadyQueue() {
        return QueueBuilder.durable(ORDER_READY_QUEUE).build();
    }

    @Bean
    Queue deliveryEventsQueue() {
        return QueueBuilder.durable(DELIVERY_EVENTS_QUEUE).build();
    }

    @Bean
    Queue scheduledTasksQueue() {
        // Optional: TTL/DLX-based scheduled queue (see explanation below)
        return QueueBuilder.durable(SCHEDULED_TASKS_QUEUE).build();
    }

    @Bean
    Binding bindOrderAccepted() {
        return BindingBuilder.bind(orderAcceptedQueue()).to(restaurantExchange()).with("restaurant.*.order.accepted");
    }

    @Bean
    Binding bindOrderRejected() {
        return BindingBuilder.bind(orderRejectedQueue()).to(restaurantExchange()).with("restaurant.*.order.rejected");
    }

    @Bean
    Binding bindOrderReady() {
        return BindingBuilder.bind(orderReadyQueue()).to(restaurantExchange()).with("restaurant.*.order.ready");
    }

    @Bean
    Binding bindDeliveryEvents() {
        return BindingBuilder.bind(deliveryEventsQueue()).to(restaurantExchange()).with("restaurant.*.delivery.*");
    }
}
