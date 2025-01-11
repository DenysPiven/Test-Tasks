package com.example.demo.service;

import com.example.demo.messaging.kafka.TransactionEvent;
import com.example.demo.exception.DuplicateReferenceException;
import com.example.demo.exception.UnsupportedStatusChangeException;
import com.example.demo.model.Balance;
import com.example.demo.model.Transaction;
import com.example.demo.model.TransactionStatus;
import com.example.demo.model.TransactionType;
import com.example.demo.repository.TransactionRepository;
import com.example.demo.repository.TransactionStatusRepository;
import com.example.demo.repository.entity.TransactionEntity;
import com.example.demo.repository.entity.TransactionStatusEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;

@Slf4j
@Component
@RequiredArgsConstructor
public class DefaultTransactionService implements TransactionService {

    private final BalanceService balanceService;
    private final TransactionRepository transactionRepository;
    private final TransactionStatusRepository transactionStatusRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    @Transactional
    public Transaction create(
            final TransactionType type,
            final String reference,
            final BigDecimal amount,
            final String currency
    ) {
        if (transactionRepository.findByReference(reference).isPresent()) {
            throw new DuplicateReferenceException("Transaction with reference '" + reference + "' already exists.");
        }

        Balance balance = balanceService.getOrCreate(currency);

        if (type == TransactionType.WITHDRAWAL) {
            balanceService.updateBalance(balance.getId(), amount.negate());
        }

        TransactionEntity transaction = new TransactionEntity(
                balance.getId(),
                reference,
                type,
                amount,
                currency
        );
        transaction = transactionRepository.save(transaction);

        saveStatusHistory(transaction, transaction.getStatus());

        eventPublisher.publishEvent(new TransactionEvent(transaction, TransactionEvent.EventType.CREATE));

        return transaction;
    }

    @Override
    @Transactional
    public Transaction updateStatus(long id, TransactionStatus newStatus) {
        TransactionEntity transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Transaction not found: " + id));

        if (transaction.getStatus() == newStatus) {
            throw new IllegalArgumentException("Status is already " + newStatus);
        }

        if (transaction.getStatus().isFinal()) {
            throw new IllegalArgumentException("Cannot update a final status: " + transaction.getStatus());
        }

        switch (newStatus) {
            case NEW -> throw new UnsupportedStatusChangeException(
                    String.format("Cannot set status to '%s' manually.", newStatus)
            );
            case PROCESSING -> handleProcessingStatus(transaction);
            case SUCCESS -> handleSuccessStatus(transaction);
            case ERROR -> handleErrorStatus(transaction);
            default -> throw new IllegalArgumentException("Unsupported status: " + newStatus);
        }

        eventPublisher.publishEvent(new TransactionEvent(transaction, TransactionEvent.EventType.UPDATE));

        return transaction;
    }

    private void handleProcessingStatus(TransactionEntity transaction) {
        updateTransactionStatus(transaction, TransactionStatus.PROCESSING);
    }

    private void handleSuccessStatus(TransactionEntity transaction) {
        if (transaction.getType() == TransactionType.DEPOSIT) {
            balanceService.updateBalance(transaction.getBalanceId(), transaction.getAmount());
        }
        updateTransactionStatus(transaction, TransactionStatus.SUCCESS);
    }

    private void handleErrorStatus(TransactionEntity transaction) {
        if (transaction.getType() == TransactionType.WITHDRAWAL) {
            balanceService.updateBalance(transaction.getBalanceId(), transaction.getAmount());
        }
        updateTransactionStatus(transaction, TransactionStatus.ERROR);
    }

    private void updateTransactionStatus(TransactionEntity transaction, TransactionStatus newStatus) {
        transaction.setStatus(newStatus);
        transactionRepository.save(transaction);
        saveStatusHistory(transaction, newStatus);
    }

    private void saveStatusHistory(TransactionEntity transaction, TransactionStatus status) {
        TransactionStatusEntity statusHistory = new TransactionStatusEntity(
                transaction.getId(),
                status
        );
        transactionStatusRepository.save(statusHistory);
    }

    @Override
    public Optional<Transaction> find(long id) {
        return transactionRepository.findById(id).map(x -> x);
    }
}
