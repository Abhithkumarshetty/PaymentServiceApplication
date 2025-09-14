package com.example.paymentserviceapplication.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payment_postings")
@Data
@NoArgsConstructor
public class PaymentPosting {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String transactionId;
    
    @Column(nullable = false)
    private String accountNumber;
    
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;
    
    @Column(nullable = false)
    private String currency;
    
    @Column(nullable = false)
    private LocalDateTime transactionTimestamp;
    
    @Column(nullable = false)
    private LocalDateTime processedTimestamp;
    
    private String description;
    private String sourceBank;
    
    @Enumerated(EnumType.STRING)
    private PostingStatus status;
    
    public enum PostingStatus {
        PENDING, PROCESSED, FAILED
    }
}