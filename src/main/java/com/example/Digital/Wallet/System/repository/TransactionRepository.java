package com.example.Digital.Wallet.System.repository;

import com.example.Digital.Wallet.System.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
