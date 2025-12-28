package com.example.Digital.Wallet.System.service;


import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class NotificationService {


    @Async
    public void sendTransferNotification(String email, BigDecimal amount) {
        try {
            //For the email delay
            Thread.sleep(1000);
            System.out.println("Sent debit notification to: " + email + "for amount:" + amount);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
