package ir.maktabsharif.kafka.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    public static final String ORDERS_PLACED_TOPIC = "orders.placed";
    public static final String ORDERS_PROCESSED_TOPIC = "orders.processed";

    @Bean
    public NewTopic ordersPlacedTopic() {
        return TopicBuilder.name(ORDERS_PLACED_TOPIC)
                .partitions(1)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic ordersProcessedTopic() {
        return TopicBuilder.name(ORDERS_PROCESSED_TOPIC)
                .partitions(1)
                .replicas(1)
                .build();
    }
}