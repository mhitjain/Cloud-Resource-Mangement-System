package com.project.crms.dao.impl;

import com.project.crms.dao.BillDAO;
import com.project.crms.model.Bill;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BillDAOImpl implements BillDAO {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public void save(Bill bill) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.persist(bill);
            session.getTransaction().commit();
        }
    }

    @Override
    public Bill findById(int billId) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Bill.class, billId);
        }
    }

    @Override
    public List<Bill> findCurrentUsageBill(int clientId) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                    "FROM Bill b WHERE b.clientId = :clientId AND b.status = 'Pending'", Bill.class)
                    .setParameter("clientId", clientId)
                    .list();
        }
    }
}