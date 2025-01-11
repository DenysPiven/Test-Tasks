package com.example.demo.messaging.kafka.producer;

import com.example.demo.messaging.kafka.TransactionEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class TransactionEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @EventListener
    public void handleTransactionEvent(TransactionEvent event) {
        String topic = "transaction";
        log.info("Publishing transaction event to Kafka: {}", event);

        kafkaTemplate.send(topic, event.toString());
    }
}
