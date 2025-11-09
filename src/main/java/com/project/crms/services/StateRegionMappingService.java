package com.project.crms.services;

import com.project.crms.model.StateRegionMapping;
import java.util.List;

public interface StateRegionMappingService {
    List<StateRegionMapping> getAllStates();
    void addStateRegionMapping(int regionId, String stateName);
}