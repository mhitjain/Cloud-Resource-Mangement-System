package com.project.crms.dao.impl;

import com.project.crms.dao.RegionDAO;
import com.project.crms.model.Region;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RegionDAOImpl implements RegionDAO {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public List<Region> findAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Region", Region.class).list();
        }
    }

    @Override
    public Region findById(int regionId) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Region.class, regionId);
        }
    }

    @Override
    public void save(Region region) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.persist(region);
            session.getTransaction().commit();
        }
    }

    @Override
    public Region findByRegionId(int regionId) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Region WHERE regionId = :regionId", Region.class)
                    .setParameter("regionId", regionId)
                    .uniqueResult();
        }
    }
}