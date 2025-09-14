package com.example.paymentserviceapplication.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepositEvent {
    private String transactionId;
    private String accountNumber;
    private BigDecimal amount;
    private String currency;
    private LocalDateTime timestamp;
    private String description;
    private String sourceBank;
}