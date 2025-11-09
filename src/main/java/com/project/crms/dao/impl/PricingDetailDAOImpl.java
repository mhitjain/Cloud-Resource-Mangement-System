package com.project.crms.dao.impl;

import com.project.crms.dao.PricingDetailDAO;
import com.project.crms.model.PricingDetail;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PricingDetailDAOImpl implements PricingDetailDAO {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public PricingDetail findById(Long detailId) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM PricingDetail WHERE detailId = :detailId", PricingDetail.class)
                    .setParameter("detailId", detailId)
                    .uniqueResult();
        }
    }

    @Override
    public List<PricingDetail> findByResourceId(Long resourceId) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                    "SELECT pd FROM PricingDetail pd WHERE pd.resource.resourceId = :resourceId", PricingDetail.class)
                    .setParameter("resourceId", resourceId)
                    .list();
        }
    }

    @Override
    public void save(PricingDetail pricingDetail) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.persist(pricingDetail);
            session.getTransaction().commit();
        }
    }

    @Override
    public List<PricingDetail> findAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM PricingDetail", PricingDetail.class).list();
        }
    }
}