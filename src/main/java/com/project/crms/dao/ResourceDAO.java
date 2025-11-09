package com.project.crms.dao;
import com.project.crms.model.Resource;
import java.util.List;

public interface ResourceDAO {
    List<Resource> findActiveResourcesForUser(String username);
    List<Resource> findByResourceTypeId(int resourceTypeId);
    Resource findById(Long resourceId);
    void updateResourceStatus(Long resourceId, String status);
    List<Resource> findAll();
    void save(Resource resource);
    Resource getResourceByName(String resourceName);
}