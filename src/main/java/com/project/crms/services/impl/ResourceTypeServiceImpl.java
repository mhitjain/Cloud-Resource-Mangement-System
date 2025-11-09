package com.project.crms.services.impl;

import com.project.crms.dao.ResourceTypeDAO;
import com.project.crms.model.ResourceType;
import com.project.crms.services.ResourceTypeService;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResourceTypeServiceImpl implements ResourceTypeService {

    @Autowired
    private ResourceTypeDAO resourceTypeDAO;

    @Override
    public List<ResourceType> getAllResourceTypes() {
        return resourceTypeDAO.findAll();
    }
    @Override
    @Transactional
    public void addResourceType(String resourceTypeName, String description) {
        ResourceType resourceType = new ResourceType();
        resourceType.setTypeName(resourceTypeName);
        resourceType.setDescription(description);
        resourceTypeDAO.save(resourceType);
    }

    @Override
    public ResourceType getResourceTypeById(int resourceTypeId) {
        return resourceTypeDAO.findById(resourceTypeId);
    }

    
}