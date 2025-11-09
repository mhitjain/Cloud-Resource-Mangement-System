package com.project.crms.dao;

import com.project.crms.model.StateRegionMapping;
import java.util.List;

public interface StateRegionMappingDAO {
    List<StateRegionMapping> findAll();
    void save(StateRegionMapping stateRegionMapping);
}