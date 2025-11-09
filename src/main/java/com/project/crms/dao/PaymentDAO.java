package com.project.crms.dao;

import com.project.crms.model.Payment;

import java.util.List;

public interface PaymentDAO {
    void save(Payment payment);
    List<Payment> findSavedPaymentMethodsByClient(Long clientId);
}