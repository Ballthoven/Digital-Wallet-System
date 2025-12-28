package com.example.Digital.Wallet.System.dto;

import lombok.Data;

@Data
public class JwtRespose {
    private Long id;
    private String token;
    private String username;

    public JwtRespose(Long id, String token, String username) {
        this.id = id;
        this.token = token;
        this.username = username;
    }
}
