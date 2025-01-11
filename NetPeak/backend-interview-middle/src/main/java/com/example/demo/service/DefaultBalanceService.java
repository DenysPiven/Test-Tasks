package com.example.demo.service;

import com.example.demo.model.Balance;
import com.example.demo.repository.BalanceRepository;
import com.example.demo.repository.entity.BalanceEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Slf4j
@Component
@RequiredArgsConstructor
public class DefaultBalanceService implements BalanceService {

    private final BalanceRepository balanceRepository;

    @Override
    @Transactional
    public Balance getOrCreate(String currency) {
        return balanceRepository.findByCurrency(currency)
                .orElseGet(() -> balanceRepository.save(new BalanceEntity(currency)));
    }

    @Override
    @Transactional
    public void updateBalance(long balanceId, BigDecimal amount) {
        BalanceEntity balance = balanceRepository.findById(balanceId)
                .orElseThrow(() -> new IllegalArgumentException("Balance not found for ID: " + balanceId));

        BigDecimal newAmount = balance.getAmount().add(amount);

        if (newAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Insufficient balance for balance ID: " + balanceId);
        }

        balance.setAmount(newAmount);
        balanceRepository.save(balance);
    }
}
