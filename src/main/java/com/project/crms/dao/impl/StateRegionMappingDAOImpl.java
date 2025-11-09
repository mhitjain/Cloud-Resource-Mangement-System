package com.project.crms.dao.impl;

import com.project.crms.dao.StateRegionMappingDAO;
import com.project.crms.model.StateRegionMapping;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StateRegionMappingDAOImpl implements StateRegionMappingDAO {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public List<StateRegionMapping> findAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM StateRegionMapping", StateRegionMapping.class).list();
        }
    }

    @Override
    public void save(StateRegionMapping stateRegionMapping) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.persist(stateRegionMapping);
            session.getTransaction().commit();
        }
    }
}
