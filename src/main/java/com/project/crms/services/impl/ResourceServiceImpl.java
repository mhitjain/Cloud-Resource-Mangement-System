package com.project.crms.services.impl;

import com.project.crms.dao.ResourceDAO;
import com.project.crms.model.Resource;
import com.project.crms.model.ResourceType;
import com.project.crms.services.ResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResourceServiceImpl implements ResourceService {

    @Autowired
    private ResourceDAO resourceDAO;

    @Autowired
    private ResourceTypeServiceImpl resourceTypeService;

    @Override
    public List<Resource> getActiveResourcesForUser(String username) {
        // Implement logic to fetch active resources for the logged-in user
        return resourceDAO.findActiveResourcesForUser(username);
    }

    @Override
    public List<Resource> getResourcesByType(int resourceTypeId) {
        return resourceDAO.findByResourceTypeId(resourceTypeId);
    }

    @Override
    public Resource getResourceById(Long resourceId) {
        return resourceDAO.findById(resourceId);
    }

    @Override
    public void updateResourceStatus(Long resourceId, String status) {
        // Implement logic to update the status of a resource
        resourceDAO.updateResourceStatus(resourceId, status);
    }

    @Override
    public List<Resource> getAllResources() {
        return resourceDAO.findAll();
    }

    @Override
    public void addResource(String resourceName, int resourceTypeId, String status, int capacity, int quantityOnHand, int thresholdValue, String zone ) {
        Resource resource = new Resource();
        resource.setName(resourceName);
        ResourceType resourceType = resourceTypeService.getResourceTypeById(resourceTypeId);
        resource.setResourceType(resourceType);
        resource.setStatus(status);
        resource.setCapacity(capacity);
        resource.setQuantityOnHand(quantityOnHand);
        resource.setThresholdValue(thresholdValue);
        resource.setZone(zone);
        resourceDAO.save(resource);
    }

    @Override
    public Resource getResourceByName(String resourceName) {
        return resourceDAO.getResourceByName(resourceName);
    }

}