package com.example.paymentserviceapplication.service;

import com.example.paymentserviceapplication.entity.PaymentPosting;
import com.example.paymentserviceapplication.model.DepositEvent;
import com.example.paymentserviceapplication.repository.PaymentPostingRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentPostingService {
    
    private final PaymentPostingRepository repository;
    
    @Transactional
    public boolean processPayment(Map<String, Object> request) {
        try {
            String paymentId = (String) request.get("paymentId");
            String accountNumber = (String) request.get("accountNumber");
            BigDecimal amount = new BigDecimal(request.get("amount").toString());
            String type = (String) request.get("type");
            String description = (String) request.get("description");
            
            // Check for duplicate
            if (repository.existsByTransactionId(paymentId)) {
                log.warn("Duplicate payment ignored: {}", paymentId);
                return false;
            }
            
            // Simulate payment processing (external gateway call)
            Thread.sleep(1000);
            
            // Create payment record
            PaymentPosting posting = new PaymentPosting();
            posting.setTransactionId(paymentId);
            posting.setAccountNumber(accountNumber);
            posting.setAmount(amount);
            posting.setCurrency("USD");
            posting.setTransactionTimestamp(LocalDateTime.now());
            posting.setProcessedTimestamp(LocalDateTime.now());
            posting.setDescription(type + ": " + description);
            posting.setSourceBank("PAYMENT_SERVICE");
            posting.setStatus(PaymentPosting.PostingStatus.PROCESSED);
            
            repository.save(posting);
            log.info("Payment processed successfully: {} - {}", paymentId, type);
            return true;
            
        } catch (Exception e) {
            log.error("Payment processing failed: {}", e.getMessage());
            return false;
        }
    }
    
    @Transactional
    public void processDepositEvent(DepositEvent event) {
        if (repository.existsByTransactionId(event.getTransactionId())) {
            log.warn("Duplicate transaction ignored: {}", event.getTransactionId());
            return;
        }
        
        PaymentPosting posting = new PaymentPosting();
        posting.setTransactionId(event.getTransactionId());
        posting.setAccountNumber(event.getAccountNumber());
        posting.setAmount(event.getAmount());
        posting.setCurrency(event.getCurrency());
        posting.setTransactionTimestamp(event.getTimestamp());
        posting.setProcessedTimestamp(LocalDateTime.now());
        posting.setDescription(event.getDescription());
        posting.setSourceBank(event.getSourceBank());
        posting.setStatus(PaymentPosting.PostingStatus.PROCESSED);
        
        repository.save(posting);
        log.info("Payment posted successfully for transaction: {}", event.getTransactionId());
    }
}