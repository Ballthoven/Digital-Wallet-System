package com.example.Digital.Wallet.System.service;


import com.example.Digital.Wallet.System.dto.TransferRequest;
import com.example.Digital.Wallet.System.exceptions.InsufficientFundsException;
import com.example.Digital.Wallet.System.exceptions.ResourceNotFoundException;
import com.example.Digital.Wallet.System.model.Transaction;
import com.example.Digital.Wallet.System.model.User;
import com.example.Digital.Wallet.System.repository.TransactionRepository;
import com.example.Digital.Wallet.System.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TransactionService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private NotificationService notificationService;

    @Transactional
    public Transaction processTransfer(Long senderId, TransferRequest transferRequest) {
        User sender = userRepository.findById(senderId)
                .orElseThrow(() -> new ResourceNotFoundException("Sender not found, Na scam"));

        User receiver = userRepository.findById(transferRequest.getReceiverId())
                .orElseThrow(() -> new ResourceNotFoundException("Receiver not found, Check the wallet address well"));

        if(sender.getBalance().compareTo(transferRequest.getAmount()) < 0) {
            throw new InsufficientFundsException("Insufficient Funds! You broke like mad");
        }

        // DEBIT AND CREDIT
        sender.setBalance(sender.getBalance().subtract(transferRequest.getAmount()));
        receiver.setBalance(receiver.getBalance().add(transferRequest.getAmount()));

        // OPTIMISTIC LOCKING
        userRepository.save(sender);
        userRepository.save(receiver);

        // LOG TRANSACTION
        Transaction transaction = Transaction.builder()
                .senderId(sender.getId())
                .receiverId(receiver.getId())
                .amount(transferRequest.getAmount())
                .currency(transferRequest.getCurrency())
                .timestamp(LocalDateTime.now())
                .status("COMPLETED")
                .build();

        Transaction savedTransaction = transactionRepository.save(transaction);
        notificationService.sendTransferNotification(sender.getEmail(), transferRequest.getAmount());

        return savedTransaction;
    }
}
