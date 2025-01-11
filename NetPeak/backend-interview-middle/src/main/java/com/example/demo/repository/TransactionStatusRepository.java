package com.example.demo.repository;

import com.example.demo.repository.entity.TransactionStatusEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionStatusRepository extends JpaRepository<TransactionStatusEntity, Long> {
}
