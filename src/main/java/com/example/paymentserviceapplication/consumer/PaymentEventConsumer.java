package com.example.paymentserviceapplication.consumer;

import com.example.paymentserviceapplication.service.PaymentPostingService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
@RequiredArgsConstructor
@Slf4j
public class PaymentEventConsumer {
    
    private final PaymentPostingService paymentPostingService;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    @KafkaListener(topics = "payment-request", groupId = "payment-service")
    public void handlePaymentRequest(String message) {
        try {
            Map<String, Object> request = objectMapper.readValue(message, Map.class);
            String paymentId = (String) request.get("paymentId");
            
            log.info("Received payment request: {}", paymentId);
            
            // Process payment
            boolean success = paymentPostingService.processPayment(request);
            
            // Send response
            Map<String, Object> response = Map.of(
                "paymentId", paymentId,
                "status", success ? "SUCCESS" : "FAILED",
                "transactionId", "TXN_" + System.currentTimeMillis(),
                "message", success ? "Payment processed successfully" : "Payment failed",
                "timestamp", java.time.LocalDateTime.now().toString()
            );
            
            String responseJson = objectMapper.writeValueAsString(response);
            kafkaTemplate.send("payment-response", responseJson);
            
            log.info("Payment response sent: {} - {}", paymentId, success ? "SUCCESS" : "FAILED");
            
        } catch (Exception e) {
            log.error("Error processing payment request: {}", e.getMessage());
        }
    }
}