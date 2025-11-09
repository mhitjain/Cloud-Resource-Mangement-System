package com.project.crms.services.impl;

import com.project.crms.dao.PricingDetailDAO;
import com.project.crms.model.PricingDetail;
import com.project.crms.model.Resource;
import com.project.crms.services.PricingDetailService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PricingDetailServiceImpl implements PricingDetailService {

    @Autowired
    private PricingDetailDAO pricingDetailDAO;

    @Autowired
    private ResourceServiceImpl resourceService;

    @Override
    public PricingDetail findById(Long detailId) {
        return pricingDetailDAO.findById(detailId);
    }

    @Override
    public List<PricingDetail> findByResourceId(Long resourceId) {
        return pricingDetailDAO.findByResourceId(resourceId);
    }

    @Override
    public void save(PricingDetail pricingDetail) {
        pricingDetailDAO.save(pricingDetail);
    }

    @Override
    public List<PricingDetail> getAllPricingDetails() {
        return pricingDetailDAO.findAll();
    }

    @Override
    public void addPricingDetail(Long resourceId, Double price, String description) {
        PricingDetail pricingDetail = new PricingDetail();
        pricingDetail.setUnitPrice(price);
        pricingDetail.setDescription(description);
        Resource resource = resourceService.getResourceById(resourceId);
        pricingDetail.setResource(resource);
        pricingDetailDAO.save(pricingDetail);
    }
}