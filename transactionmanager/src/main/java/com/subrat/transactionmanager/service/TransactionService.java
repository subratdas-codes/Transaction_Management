package com.subrat.transactionmanager.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.subrat.transactionmanager.entity.Transaction;
import com.subrat.transactionmanager.repository.TransactionRepository;

@Service
public class TransactionService {

    private final TransactionRepository repository;

    public TransactionService(TransactionRepository repository) {
        this.repository = repository;
    }

    // ✅ SAVE TRANSACTION
    public Transaction save(Transaction transaction, String userEmail) {
        transaction.setUserEmail(userEmail);
        return repository.save(transaction);
    }

    // ✅ GET ALL USER TRANSACTIONS
    public List<Transaction> getAll(String userEmail) {
        return repository.findByUserEmail(userEmail);
    }

    // ✅ FILTER BY DATE RANGE
    public List<Transaction> filterByDate(
            String userEmail,
            LocalDate start,
            LocalDate end
    ) {
        return repository.findByUserEmailAndDateBetween(
                userEmail, start, end
        );
    }

    // ✅ DELETE (SECURE)
    public void delete(Long id, String userEmail) {

        Transaction transaction = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        // 🔐 Ownership check
        if (!transaction.getUserEmail().equals(userEmail)) {
            throw new RuntimeException("Unauthorized delete attempt");
        }

        repository.deleteById(id);
    }
}
