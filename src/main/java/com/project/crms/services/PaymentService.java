package com.project.crms.services;

import com.project.crms.model.Payment;

import java.util.List;

public interface PaymentService {
    boolean processPayment(Payment payment, String cvv);
    void save(Payment payment);
    List<Payment> findSavedPaymentMethodsByClient(Long clientId);
}