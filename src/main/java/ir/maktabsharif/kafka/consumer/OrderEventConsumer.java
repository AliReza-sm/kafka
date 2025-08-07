package ir.maktabsharif.kafka.consumer;

import ir.maktabsharif.kafka.entity.Order;
import ir.maktabsharif.kafka.events.OrderPlacedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import ir.maktabsharif.kafka.repository.OrderRepository;

import static ir.maktabsharif.kafka.config.KafkaTopicConfig.ORDERS_PROCESSED_TOPIC;

@Service
public class OrderEventConsumer {

    private final OrderRepository orderRepository;

    public OrderEventConsumer(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @KafkaListener(topics = ORDERS_PROCESSED_TOPIC, groupId = "${spring.kafka.consumer.group-id}")
    public void consumeProcessedOrderEvent(OrderPlacedEvent event) {
        Order order = orderRepository.findById(event.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus("COMPLETED");
        orderRepository.save(order);
        System.out.println("consumer");
    }
}