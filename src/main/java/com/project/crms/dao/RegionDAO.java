package com.project.crms.dao;

import com.project.crms.model.Region;

import java.util.List;

public interface RegionDAO {
    List<Region> findAll();
    Region findById(int regionId);
    void save(Region region);
    Region findByRegionId(int regionId);
}