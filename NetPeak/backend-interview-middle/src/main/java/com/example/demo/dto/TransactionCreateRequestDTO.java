package com.example.demo.dto;

import com.example.demo.model.TransactionType;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class TransactionCreateRequestDTO {

    @NotNull(message = "Transaction type cannot be null")
    @JsonProperty(value = "type")
    private TransactionType type;

    @NotNull(message = "Amount cannot be null")
    @DecimalMin(value = "0.01", message = "Amount must be greater than or equal to 0.01")
    @JsonProperty(value = "amount")
    private BigDecimal amount;

    @NotBlank(message = "Currency cannot be blank")
    @Size(min = 3, max = 3, message = "Currency must be a 3-letter code")
    @JsonProperty(value = "currency")
    private String currency;

    @NotBlank(message = "Reference cannot be blank")
    @Size(max = 64, message = "Reference must not exceed 64 characters")
    @JsonProperty(value = "reference")
    private String reference;
}
