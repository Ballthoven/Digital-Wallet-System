package com.example.Digital.Wallet.System.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class SignupRequest {
    private String username;
    private String password;
    private String email;
    private BigDecimal initialBalance;
}
