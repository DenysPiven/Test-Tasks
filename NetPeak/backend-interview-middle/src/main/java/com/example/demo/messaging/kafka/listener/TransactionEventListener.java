package com.example.demo.messaging.kafka.listener;

import com.example.demo.messaging.kafka.TransactionEvent;
import com.example.demo.repository.TransactionDocumentRepository;
import com.example.demo.repository.document.TransactionDocument;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class TransactionEventListener {

    private final TransactionDocumentRepository repository;
    private final ObjectMapper objectMapper;

    @KafkaListener(topics = "transaction", groupId = "demo-consumer-group")
    public void listen(String message) {
        try {
            TransactionEvent event = objectMapper.readValue(message, TransactionEvent.class);

            TransactionDocument transactionDocument = objectMapper.convertValue(event.transaction(), TransactionDocument.class);

            repository.save(transactionDocument);
            log.info("Saved transaction to MongoDB: {}", transactionDocument);

        } catch (Exception e) {
            log.error("Error processing Kafka message: {}", message, e);
        }
    }
}
