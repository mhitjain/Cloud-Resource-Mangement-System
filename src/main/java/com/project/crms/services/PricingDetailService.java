package com.project.crms.services;

import java.util.List;

import com.project.crms.model.PricingDetail;

public interface PricingDetailService {
    PricingDetail findById(Long detailId);
    List<PricingDetail> findByResourceId(Long resourceId);
    void save(PricingDetail pricingDetail);
    List<PricingDetail> getAllPricingDetails();
    void addPricingDetail(Long resourceId, Double price, String description);
}