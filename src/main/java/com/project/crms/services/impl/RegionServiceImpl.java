package com.project.crms.services.impl;

import com.project.crms.dao.RegionDAO;
import com.project.crms.model.Region;
import com.project.crms.services.RegionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegionServiceImpl implements RegionService {

    @Autowired
    private RegionDAO regionDAO;

    @Override
    public List<Region> getAllRegions() {
        return regionDAO.findAll();
    }

    @Override
    public void addRegion(String regionName) {
        Region region = new Region();
        region.setRegionName(regionName);
        regionDAO.save(region);
    }

    @Override
    public Region getRegionById(int regionId) {
        return regionDAO.findByRegionId(regionId);
    }
}