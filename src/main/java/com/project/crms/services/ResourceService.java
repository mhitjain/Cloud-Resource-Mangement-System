package com.project.crms.services;
import com.project.crms.model.Resource;
import java.util.List;

public interface ResourceService {
    List<Resource> getActiveResourcesForUser(String username);
    List<Resource> getResourcesByType(int resourceTypeId);
    Resource getResourceById(Long resourceId);
    void updateResourceStatus(Long resourceId, String status);
    List<Resource> getAllResources();
    void addResource(String resourceName, int resourceTypeId, String status, int capacity, int quantityOnHand, int thresholdValue, String zone);
    Resource getResourceByName(String resourceName);
}