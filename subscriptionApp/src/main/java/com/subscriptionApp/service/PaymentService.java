package com.subscriptionApp.service;

import com.subscriptionApp.entity.Payment;
import com.subscriptionApp.entity.Subscription;
import com.subscriptionApp.enums.PaymentStatus;
import com.subscriptionApp.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public Payment processPayment(Subscription subscription, BigDecimal amount) {
        // Here we would integrate with a payment gateway.
        // For now, we simulate a successful payment.

        Payment payment = Payment.builder()
                .subscription(subscription)
                .amount(amount)
                .paymentDate(LocalDateTime.now())
                .status(PaymentStatus.SUCCESS)
                .build();

        return paymentRepository.save(payment);
    }
}
