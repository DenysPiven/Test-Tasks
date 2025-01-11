package com.example.demo.dto;

import com.example.demo.model.TransactionStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class TransactionStatusUpdateRequestDTO {

    @NotNull(message = "Status cannot be null")
    private TransactionStatus status;
}
