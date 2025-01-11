package com.example.demo.messaging.kafka;

import com.example.demo.repository.entity.TransactionEntity;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record TransactionEvent(
        @JsonProperty("transaction") TransactionEntity transaction,
        @JsonProperty("eventType") EventType eventType
) {
    public enum EventType {
        CREATE, UPDATE
    }

    @Override
    public String toString() {
        try {
            return new ObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error serializing TransactionEvent to JSON", e);
        }
    }
}
