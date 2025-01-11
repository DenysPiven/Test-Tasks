package com.example.demo.controller;

import com.example.demo.dto.TransactionCreateRequestDTO;
import com.example.demo.dto.TransactionCreateResponseDTO;
import com.example.demo.dto.TransactionStatusUpdateRequestDTO;
import com.example.demo.dto.TransactionStatusUpdateResponseDTO;
import com.example.demo.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/transaction")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public TransactionCreateResponseDTO create(@RequestBody @Valid TransactionCreateRequestDTO dto) {
        var transaction = transactionService.create(
                dto.getType(),
                dto.getReference(),
                dto.getAmount(),
                dto.getCurrency()
        );

        return new TransactionCreateResponseDTO(transaction.getId());
    }

    @PutMapping("/{id}/status")
    public TransactionStatusUpdateResponseDTO updateStatus(
            @PathVariable long id,
            @RequestBody @Valid TransactionStatusUpdateRequestDTO dto
    ) {
        var transaction = transactionService.updateStatus(id, dto.getStatus());
        return new TransactionStatusUpdateResponseDTO(transaction.getId(), transaction.getStatus());
    }

}
