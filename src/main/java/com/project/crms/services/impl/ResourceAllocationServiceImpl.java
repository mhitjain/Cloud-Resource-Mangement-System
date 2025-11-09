package com.project.crms.services.impl;

import com.project.crms.dao.ResourceAllocationDAO;
import com.project.crms.model.ResourceAllocation;
import com.project.crms.services.ResourceAllocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ResourceAllocationServiceImpl implements ResourceAllocationService {

    @Autowired
    private ResourceAllocationDAO resourceAllocationDAO;

    @Override
    public void allocateResource(ResourceAllocation allocation) {
        resourceAllocationDAO.save(allocation);
    }

    @Override
    public void updateResourceAllocation(ResourceAllocation allocation) {
        resourceAllocationDAO.update(allocation);
    }

    @Override
    public ResourceAllocation findAllocationByAllocationId(Long allocationId) {
        return resourceAllocationDAO.findAllocationByAllocationId(allocationId);
    }

    @Override
    public List<ResourceAllocation> getResourceAllocationsForUser(String username) {
        return resourceAllocationDAO.getResourceAllocationsForUser(username);
    }

    @Override
    public ResourceAllocation findActiveAllocationByResourceId(Long resourceId) {
        return resourceAllocationDAO.findActiveAllocationByResourceId(resourceId);
    }
}