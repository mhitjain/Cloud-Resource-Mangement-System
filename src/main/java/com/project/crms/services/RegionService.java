package com.project.crms.services;

import com.project.crms.model.Region;

import java.util.List;

public interface RegionService {
    List<Region> getAllRegions();
    void addRegion(String regionName);
    Region getRegionById(int regionId);
}