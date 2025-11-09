package com.project.crms.dao.impl;

import com.project.crms.dao.ResourceAllocationDAO;
import com.project.crms.model.ResourceAllocation;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class ResourceAllocationDAOImpl implements ResourceAllocationDAO {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public void save(ResourceAllocation allocation) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.persist(allocation);
            session.getTransaction().commit();
        }
    }

    @Override
    public void update(ResourceAllocation allocation) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.merge(allocation);
            session.getTransaction().commit();
        }
    }

    @Override
    public ResourceAllocation findAllocationByAllocationId(Long allocationId) {
        try (Session session = sessionFactory.openSession()) {
            ResourceAllocation allocation = session.createQuery("FROM ResourceAllocation ra WHERE ra.allocationId = :allocationId", ResourceAllocation.class)
                    .setParameter("allocationId", allocationId)
                    .uniqueResult();
            return allocation;
        }
    }

    @Override
    public List<ResourceAllocation> getResourceAllocationsForUser(String username) {
        try (Session session = sessionFactory.openSession()) {
            List<ResourceAllocation> allocations = session.createQuery(
                    "SELECT ra FROM ResourceAllocation ra " +
                    "JOIN ra.client c " +
                    "JOIN c.user u " +
                    "WHERE u.username = :username", ResourceAllocation.class)
                    .setParameter("username", username)
                    .list();
            return allocations;
        }
    }

    @Override
    public ResourceAllocation findActiveAllocationByResourceId(Long resourceId) {
        try (Session session = sessionFactory.openSession()) {
            ResourceAllocation allocation = session.createQuery(
                    "FROM ResourceAllocation ra " +
                    "WHERE ra.resource.resourceId = :resourceId " +
                    "AND status='Approved'", ResourceAllocation.class)
                    .setParameter("resourceId", resourceId)
                    .uniqueResult();
            return allocation;
        }
    }
}