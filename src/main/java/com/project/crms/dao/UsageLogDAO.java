package com.project.crms.dao;

import com.project.crms.model.UsageLog;
import java.util.Date;
import java.util.List;

public interface UsageLogDAO {
    void save(UsageLog usageLog);
    void update(UsageLog usageLog);
    List<UsageLog> findUsageLogsForUser(String username);
    List<UsageLog> findUsageLogsForUser(String username, int limit, int size);
    UsageLog findActiveUsageByAllocationId(Long allocationId);
    List<UsageLog> findUsageLogsBetweenDates(Date startDate, Date endDate);
    List<UsageLog> findUsageLogsForResourceBetweenDates(long resourceId, Date startDate, Date endDate);
}