package com.example.Digital.Wallet.System.driver;

import com.example.Digital.Wallet.System.dto.TransferRequest;
import com.example.Digital.Wallet.System.model.Transaction;
import com.example.Digital.Wallet.System.security.UserDetailsImplementation;
import com.example.Digital.Wallet.System.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transaction")
public class TransactionDriver {
    @Autowired
    private TransactionService transactionService;

    @PostMapping("/transfer")
    public ResponseEntity<Transaction> sendFunds(
            @AuthenticationPrincipal UserDetailsImplementation userDetailsImplementation,
            @RequestBody TransferRequest transferRequest){
        Transaction transaction =transactionService.processTransfer(userDetailsImplementation.getId(), transferRequest);
        return ResponseEntity.ok(transaction);
    }

}
