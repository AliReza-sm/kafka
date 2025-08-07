package ir.maktabsharif.kafka.producer;

import ir.maktabsharif.kafka.events.OrderPlacedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import static ir.maktabsharif.kafka.config.KafkaTopicConfig.ORDERS_PLACED_TOPIC;

@Service
public class OrderEventProducer {
    private final KafkaTemplate<String, OrderPlacedEvent> kafkaTemplate;

    public OrderEventProducer(KafkaTemplate<String, OrderPlacedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrderPlacedEvent(OrderPlacedEvent event) {
        String key = event.getOrderId().toString();
        this.kafkaTemplate.send(ORDERS_PLACED_TOPIC, key, event);
        System.out.println("producer");
    }
}