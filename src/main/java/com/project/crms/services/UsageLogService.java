package com.project.crms.services;

import com.project.crms.model.UsageLog;

import java.util.Date;
import java.util.List;

public interface UsageLogService {
    List<UsageLog> getUsageLogsForUser(String username);
    void startUsageLog(Long allocationId, Date startTime);
    void stopUsageLog(Long allocationId, Date endTime, Float usageAmount, Float totalCost);
    UsageLog findActiveUsageLog(Long ResourceId);
    List<UsageLog> getUsageLogsBetweenDates(Date startDate, Date endDate);
    List<UsageLog> getUsageLogsForResourceBetweenDates(long resourceId, Date startDate, Date endDate);
    List<UsageLog> getUsageLogsForUserSortedByEndTime(String username, int limit, int size);
}