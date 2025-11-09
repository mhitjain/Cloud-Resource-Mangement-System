package com.project.crms.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "PRICINGDETAIL")
public class PricingDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "DETAILID")
    private Long detailId;

    @ManyToOne
    @JoinColumn(name = "RESOURCEID", nullable = false)
    private Resource resource;

    @Column(name = "UNITPRICE")
    private Double unitPrice;

    @Column(name = "DESCRIPTION", length = 200)
    private String description;

    @OneToMany
    @JoinColumn(name = "DETAILID")
    private List<ResourceAllocation> resourceAllocations;

    // Getters and Setters
    public Long getDetailId() {
        return detailId;
    }

    public void setDetailId(Long detailId) {
        this.detailId = detailId;
    }

    public Resource getResource() {
        return resource;
    }

    public void setResource(Resource resource) {
        this.resource = resource;
    }

    public Double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<ResourceAllocation> getResourceAllocations() {
        return resourceAllocations;
    }

    public void setResourceAllocations(List<ResourceAllocation> resourceAllocations) {
        this.resourceAllocations = resourceAllocations;
    }

    @Override
    public String toString() {
        return "PricingDetail{" +
                "detailId=" + detailId +
                ", resource=" + resource +
                ", unitPrice=" + unitPrice +
                ", description='" + description + '\'' +
                '}';
    }
}