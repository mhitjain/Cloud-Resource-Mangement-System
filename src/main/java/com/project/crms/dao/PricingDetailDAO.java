package com.project.crms.dao;

import java.util.List;

import com.project.crms.model.PricingDetail;

public interface PricingDetailDAO {
    PricingDetail findById(Long detailId);
    List<PricingDetail> findByResourceId(Long resourceId);
    void save(PricingDetail pricingDetail);
    List<PricingDetail> findAll();

}