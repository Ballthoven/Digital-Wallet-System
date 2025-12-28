package com.example.Digital.Wallet.System.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class TransferRequest {
        private Long receiverId;
        private BigDecimal amount;
        private String currency;
    }

