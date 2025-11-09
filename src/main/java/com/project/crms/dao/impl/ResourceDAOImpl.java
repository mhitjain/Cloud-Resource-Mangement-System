package com.project.crms.dao.impl;

import com.project.crms.dao.ResourceDAO;
import com.project.crms.model.Resource;
import com.project.crms.model.ResourceAllocation;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class ResourceDAOImpl implements ResourceDAO {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public List<Resource> findActiveResourcesForUser(String username) {
        try (Session session = sessionFactory.openSession()) {
            // Fetch resource allocations for the user
            List<ResourceAllocation> allocations = session.createQuery(
                    "FROM ResourceAllocation a WHERE a.client.user.username = :username AND a.status = 'Approved'", ResourceAllocation.class)
                    .setParameter("username", username)
                    .list();

            // Extract resource IDs from the allocations
            List<Long> resourceIds = allocations.stream()
                    .map(allocation -> allocation.getResource().getResourceId())
                    .collect(Collectors.toList());

            // Fetch resources using the resource IDs
            return session.createQuery("FROM Resource r WHERE r.resourceId IN :resourceIds", Resource.class)
                    .setParameter("resourceIds", resourceIds)
                    .list();
        }
    }

    @Override
    public List<Resource> findByResourceTypeId(int resourceTypeId) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Resource WHERE resourceType.id = :resourceTypeId and status = 'Active'", Resource.class)
                    .setParameter("resourceTypeId", resourceTypeId)
                    .list();
        }
    }

    @Override
    public Resource findById(Long resourceId) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Resource.class, resourceId);
        }
    }

    @Override
    public void updateResourceStatus(Long resourceId, String status) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            Resource resource = session.get(Resource.class, resourceId);
            resource.setStatus(status);
            session.getTransaction().commit();
        }
    }

    @Override
    public List<Resource> findAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Resource", Resource.class).list();
        }
    }

    @Override
    public void save(Resource resource) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.persist(resource);
            session.getTransaction().commit();
        }
    }

    @Override
    public Resource getResourceByName(String resourceName) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Resource WHERE name = :resourceName", Resource.class)
                    .setParameter("resourceName", resourceName)
                    .uniqueResult();
        }
    }
}