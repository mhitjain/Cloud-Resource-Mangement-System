package com.project.crms.services.impl;

import com.project.crms.dao.PaymentDAO;
import com.project.crms.model.Payment;
import com.project.crms.services.PaymentService;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentDAO paymentDAO;

    @Override
    @Transactional
    public boolean processPayment(Payment payment, String cvv) {
        // Implement payment processing logic here
        return true; // Assume payment is successful for this example
    }

    @Override
    @Transactional
    public void save(Payment payment) {
        paymentDAO.save(payment);
    }

    @Override
    @Transactional
    public List<Payment> findSavedPaymentMethodsByClient(Long clientId) {
        return paymentDAO.findSavedPaymentMethodsByClient(clientId);
    }
}