package com.project.crms.services.impl;

import com.project.crms.model.Region;
import com.project.crms.model.StateRegionMapping;
import com.project.crms.dao.StateRegionMappingDAO;
import com.project.crms.services.RegionService;
import com.project.crms.services.StateRegionMappingService;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class StateRegionMappingServiceImpl implements StateRegionMappingService {

    @Autowired
    private StateRegionMappingDAO stateRegionMappingDAO;

    @Autowired
    private RegionService regionService;

    @Override
    @Transactional
    public List<StateRegionMapping> getAllStates() {
        return stateRegionMappingDAO.findAll();
    }

    @Override
    @Transactional
    public void addStateRegionMapping(int regionId, String stateName) {
        StateRegionMapping stateRegionMapping = new StateRegionMapping();
        stateRegionMapping.setStateCode(stateName);
        Region region = regionService.getRegionById(regionId);
        stateRegionMapping.setRegion(region);
        stateRegionMappingDAO.save(stateRegionMapping);
    }
}