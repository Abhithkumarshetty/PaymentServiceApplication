package com.example.paymentserviceapplication.controller;

import com.example.paymentserviceapplication.model.DepositEvent;
import com.example.paymentserviceapplication.service.PaymentPostingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {
    
    private final PaymentPostingService paymentPostingService;
    
    @PostMapping("/test-deposit")
    public ResponseEntity<String> testDeposit(@RequestBody TestDepositRequest request) {
        DepositEvent event = new DepositEvent(
            UUID.randomUUID().toString(),
            request.getAccountNumber(),
            request.getAmount(),
            "USD",
            LocalDateTime.now(),
            "Test deposit via REST API",
            "TEST_BANK"
        );
        
        paymentPostingService.processDepositEvent(event);
        return ResponseEntity.ok("Deposit processed successfully");
    }
    
    public static class TestDepositRequest {
        private String accountNumber;
        private BigDecimal amount;
        
        public String getAccountNumber() { return accountNumber; }
        public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
        public BigDecimal getAmount() { return amount; }
        public void setAmount(BigDecimal amount) { this.amount = amount; }
    }
}