package com.project.crms.services;

import com.project.crms.model.ResourceAllocation;
import java.util.List;

public interface ResourceAllocationService {
    void allocateResource(ResourceAllocation allocation);
    ResourceAllocation findAllocationByAllocationId(Long allocationId);
    List<ResourceAllocation> getResourceAllocationsForUser(String username);
    ResourceAllocation findActiveAllocationByResourceId(Long resourceId);
    void updateResourceAllocation(ResourceAllocation allocation);
}