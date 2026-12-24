package com.example.orders;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;

import java.util.Map;
import java.util.concurrent.ExecutionException;

/** The application: it publishes the events of the orders contract to Kafka. */
public final class OrderEvents implements AutoCloseable {

    private final KafkaProducer<String, String> producer;

    /**
     * @param bootstrapServers the Kafka broker, as this application reaches it
     */
    public OrderEvents(String bootstrapServers) {
        this.producer = new KafkaProducer<>(Map.of(
                ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers,
                ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName(),
                ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName()));
    }

    /**
     * Publishes that a customer placed an order, and returns once Kafka has it.
     *
     * @param topic    where to publish it
     * @param orderId  the order's identifier
     * @param quantity how many items were ordered
     */
    public void orderPlaced(String topic, String orderId, int quantity) {
        String event = "{\"orderId\":\"%s\",\"quantity\":%d}".formatted(orderId, quantity);
        try {
            producer.send(new ProducerRecord<>(topic, orderId, event)).get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while publishing order " + orderId + ".", e);
        } catch (ExecutionException e) {
            throw new IllegalStateException("Could not publish order " + orderId + ".", e.getCause());
        }
    }

    @Override
    public void close() {
        producer.close();
    }
}
