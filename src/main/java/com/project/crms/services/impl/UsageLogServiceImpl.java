package com.project.crms.services.impl;

import com.project.crms.dao.UsageLogDAO;
import com.project.crms.model.UsageLog;
import com.project.crms.services.UsageLogService;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsageLogServiceImpl implements UsageLogService {

    @Autowired
    private UsageLogDAO usageLogDAO;

    @Autowired
    private ResourceAllocationServiceImpl resourceAllocationService;

    @Override
    @Transactional
    public List<UsageLog> getUsageLogsForUser(String username) {
        return usageLogDAO.findUsageLogsForUser(username);
    }

    @Override
    @Transactional
    public void startUsageLog(Long allocationId, Date startTime) {
        UsageLog usageLog = new UsageLog();
        usageLog.setAllocation(resourceAllocationService.findAllocationByAllocationId(allocationId));
        usageLog.setStartTime(new Timestamp(startTime.getTime()));
        System.out.println("UsageLogServiceImpl: startUsageLog: usageLog: " + usageLog);
        usageLogDAO.save(usageLog);
    }

    @Override
    @Transactional
    public void stopUsageLog(Long allocationId, Date endTime, Float usageAmount, Float totalCost) {
        UsageLog usageLog = usageLogDAO.findActiveUsageByAllocationId(allocationId);
        if (usageLog != null) {
            usageLog.setEndTime(new Timestamp(endTime.getTime()));
            usageLog.setUsageAmount(usageAmount);
            usageLog.setTotalCost(totalCost);
            usageLogDAO.update(usageLog);
        }
    }
    @Override
    @Transactional
    public UsageLog findActiveUsageLog(Long allocationId) {
        return usageLogDAO.findActiveUsageByAllocationId(allocationId);
    }

    @Override
    public List<UsageLog> getUsageLogsBetweenDates(Date startDate, Date endDate) {
        return usageLogDAO.findUsageLogsBetweenDates(startDate, endDate);
    }

    @Override
    public List<UsageLog> getUsageLogsForResourceBetweenDates(long resourceId, Date startDate, Date endDate) {
        return usageLogDAO.findUsageLogsForResourceBetweenDates(resourceId, startDate, endDate);
    }

    @Override
    @Transactional
    public List<UsageLog> getUsageLogsForUserSortedByEndTime(String username, int page, int size) {
        int offset = (page - 1) * size;
        List<UsageLog> usageLogs = usageLogDAO.findUsageLogsForUser(username, offset, size);
        return usageLogs.stream()
                .filter(log -> log.getEndTime() != null)
                .sorted((log1, log2) -> log2.getEndTime().compareTo(log1.getEndTime()))
                .collect(Collectors.toList());
    }


}