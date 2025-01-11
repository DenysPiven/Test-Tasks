package com.example.demo.repository.entity;

import com.example.demo.model.TransactionStatus;
import com.example.demo.repository.converter.TransactionStatusConverter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "transaction_status")
@NoArgsConstructor
public class TransactionStatusEntity {

    @Id
    @Getter
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Column(name = "transaction_id", nullable = false, updatable = false)
    private Long transactionId;

    @Getter
    @Column(name = "status", nullable = false, updatable = false)
    @Convert(converter = TransactionStatusConverter.class)
    private TransactionStatus status;

    @Getter
    @Column(name = "updated_at", nullable = false, updatable = false)
    private LocalDateTime updatedAt;

    public TransactionStatusEntity(Long transactionId, TransactionStatus status) {
        this.transactionId = transactionId;
        this.status = status;
        this.updatedAt = LocalDateTime.now();
    }
}
