package com.example.Digital.Wallet.System.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;



@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    @Column(unique = true)
    private String username;

    private String password;

    private String email;

    private String role;

    //To handle precision of the balance
    @Column(precision = 19, scale = 5)
    private BigDecimal balance;


    //Concurrency Lock
    @Version
    private Long version;

}
