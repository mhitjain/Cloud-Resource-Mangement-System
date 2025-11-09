package com.project.crms.dao.impl;

import com.project.crms.dao.PaymentDAO;
import com.project.crms.model.Payment;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PaymentDAOImpl implements PaymentDAO {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public void save(Payment payment) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.persist(payment);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    @Override
    public List<Payment> findSavedPaymentMethodsByClient(Long clientId) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Payment WHERE client.clientId = :clientId", Payment.class)
                    .setParameter("clientId", clientId)
                    .list();
        }
    }
}