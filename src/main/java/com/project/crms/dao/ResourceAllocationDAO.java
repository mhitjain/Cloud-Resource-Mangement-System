package com.project.crms.dao;

import java.util.List;

import com.project.crms.model.ResourceAllocation;

public interface ResourceAllocationDAO {
    void save(ResourceAllocation allocation);
    void update(ResourceAllocation allocation);
    ResourceAllocation findAllocationByAllocationId(Long allocationId);
    List<ResourceAllocation> getResourceAllocationsForUser(String username);
    ResourceAllocation findActiveAllocationByResourceId(Long resourceId);
}