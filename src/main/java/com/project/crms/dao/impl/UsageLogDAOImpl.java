package com.project.crms.dao.impl;

import com.project.crms.dao.UsageLogDAO;
import com.project.crms.model.UsageLog;
import java.util.Date;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UsageLogDAOImpl implements UsageLogDAO {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public void save(UsageLog usageLog) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.persist(usageLog);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null && transaction.getStatus().canRollback()) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    @Override
    public void update(UsageLog usageLog) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.merge(usageLog);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null && transaction.getStatus().canRollback()) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    @Override
    public List<UsageLog> findUsageLogsForUser(String username, int offset, int limit) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM UsageLog WHERE allocation.client.user.username = :username", UsageLog.class)
                    .setParameter("username", username)
                    .setFirstResult(offset)
                    .setMaxResults(limit)
                    .list();
        }
    }

    @Override
    public UsageLog findActiveUsageByAllocationId(Long allocationId) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM UsageLog WHERE allocation.id = :allocationId AND endTime IS NULL", UsageLog.class)
                    .setParameter("allocationId", allocationId)
                    .uniqueResult();
        }
    }

    @Override
    public List<UsageLog> findUsageLogsBetweenDates(Date startDate, Date endDate) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM UsageLog WHERE startTime BETWEEN :startDate AND :endDate", UsageLog.class)
                    .setParameter("startDate", startDate)
                    .setParameter("endDate", endDate)
                    .list();
        }
    }

    @Override
    public List<UsageLog> findUsageLogsForResourceBetweenDates(long resourceId, Date startDate, Date endDate) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM UsageLog WHERE allocation.resource.resourceId = :resourceId AND startTime BETWEEN :startDate AND :endDate", UsageLog.class)
                    .setParameter("resourceId", resourceId)
                    .setParameter("startDate", startDate)
                    .setParameter("endDate", endDate)
                    .list();
        }
    }

    @Override
    public List<UsageLog> findUsageLogsForUser(String username) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM UsageLog WHERE allocation.client.user.username = :username", UsageLog.class)
                    .setParameter("username", username)
                    .list();
        }
    }
    
}