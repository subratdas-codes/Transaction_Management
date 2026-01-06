package com.subrat.transactionmanager.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.subrat.transactionmanager.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByUserEmail(String userEmail);

    List<Transaction> findByUserEmailAndDateBetween(
            String userEmail,
            LocalDate start,
            LocalDate end
    );
}
