package com.example.demo.dto;

import com.example.demo.model.TransactionStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TransactionStatusUpdateResponseDTO {
    private long transactionId;
    private TransactionStatus status;
}
