package com.project.crms.dao;

import com.project.crms.model.ResourceType;
import java.util.List;

public interface ResourceTypeDAO {
    List<ResourceType> findAll();
    void save(ResourceType resourceType);
    ResourceType findById(int resourceTypeId);
}