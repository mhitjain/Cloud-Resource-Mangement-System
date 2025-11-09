package com.project.crms.services;

import com.project.crms.model.ResourceType;
import java.util.List;

public interface ResourceTypeService {
    List<ResourceType> getAllResourceTypes();
    void addResourceType(String resourceTypeName, String description);
    ResourceType getResourceTypeById(int resourceTypeId);
}