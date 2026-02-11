package com.subscriptionApp.controller;

import com.subscriptionApp.entity.Payment;
import com.subscriptionApp.entity.Subscription;
import com.subscriptionApp.repository.SubscriptionRepository;
import com.subscriptionApp.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;
    private final SubscriptionRepository subscriptionRepository;

    @PostMapping
    public ResponseEntity<Payment> processPayment(@RequestParam Long subscriptionId, @RequestParam BigDecimal amount) {
        Subscription subscription = subscriptionRepository.findById(subscriptionId)
                .orElseThrow(() -> new RuntimeException("Subscription not found"));

        return ResponseEntity.ok(paymentService.processPayment(subscription, amount));
    }
}
