package ir.maktabsharif.kafka.streams;

import ir.maktabsharif.kafka.config.KafkaTopicConfig;
import ir.maktabsharif.kafka.events.OrderPlacedEvent;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.kstream.Consumed;
import org.apache.kafka.streams.kstream.KStream;
import org.apache.kafka.streams.kstream.Produced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.support.serializer.JsonSerde;

@Configuration
public class OrderStreamProcessor {

    @Bean
    public KStream<String, OrderPlacedEvent> kStream(StreamsBuilder streamsBuilder) {
        JsonSerde<OrderPlacedEvent> orderPlacedEventSerde = new JsonSerde<>(OrderPlacedEvent.class);
        KStream<String, OrderPlacedEvent> stream = streamsBuilder
                .stream(KafkaTopicConfig.ORDERS_PLACED_TOPIC,
                        Consumed.with(Serdes.String(), orderPlacedEventSerde));

        stream.peek((key, event) -> {
                    System.out.println("Stream processing event for orderId '" + key + "'");
                })
                .to(KafkaTopicConfig.ORDERS_PROCESSED_TOPIC,
                        Produced.with(Serdes.String(), orderPlacedEventSerde));

        return stream;
    }
}