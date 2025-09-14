package com.example.paymentserviceapplication.repository;

import com.example.paymentserviceapplication.entity.PaymentPosting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentPostingRepository extends JpaRepository<PaymentPosting, Long> {
    Optional<PaymentPosting> findByTransactionId(String transactionId);
    boolean existsByTransactionId(String transactionId);
}