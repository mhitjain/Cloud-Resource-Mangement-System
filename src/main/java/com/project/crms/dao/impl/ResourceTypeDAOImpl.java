package com.project.crms.dao.impl;

import com.project.crms.dao.ResourceTypeDAO;
import com.project.crms.model.ResourceType;

import jakarta.transaction.Transactional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ResourceTypeDAOImpl implements ResourceTypeDAO {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public List<ResourceType> findAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM ResourceType", ResourceType.class).list();
        }
    } 
    @Override
    @Transactional
    public void save(ResourceType resourceType) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.persist(resourceType);
            session.getTransaction().commit();
        }
    }
    
    @Override
    public ResourceType findById(int resourceTypeId) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(ResourceType.class, resourceTypeId);
        }
    }
}