package com.project.crms.model;

import jakarta.persistence.*;
import java.util.List;


@Entity
@Table(name = "RESOURCETABLE")
public class Resource {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "RESOURCEID")
    private Long resourceId;

    @ManyToOne
    @JoinColumn(name = "RESOURCETYPEID", nullable = false)
    private ResourceType resourceType;

    @Column(name = "NAME", nullable = false, length = 100)
    private String name;

    @Column(name = "STATUS", length = 20)
    private String status;

    @Column(name = "CAPACITY")
    private Integer capacity;

    @Column(name = "QUANTITYONHAND")
    private Integer quantityOnHand;

    @Column(name = "THRESHOLDVALUE")
    private Integer thresholdValue;

    @Column(name = "ZONE", length = 40)
    private String zone;

    @OneToMany
    @JoinColumn(name = "RESOURCEID")
    private List<PricingDetail> pricingDetails;

    @OneToMany
    @JoinColumn(name = "RESOURCEID")
    private List<ResourceAllocation> resourceAllocations;

    // Getters and Setters
    public Long getResourceId() {
        return resourceId;
    }

    public void setResourceId(Long resourceId) {
        this.resourceId = resourceId;
    }

    public ResourceType getResourceType() {
        return resourceType;
    }

    public void setResourceType(ResourceType resourceType) {
        this.resourceType = resourceType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Integer getQuantityOnHand() {
        return quantityOnHand;
    }

    public void setQuantityOnHand(Integer quantityOnHand) {
        this.quantityOnHand = quantityOnHand;
    }

    public Integer getThresholdValue() {
        return thresholdValue;
    }

    public void setThresholdValue(Integer thresholdValue) {
        this.thresholdValue = thresholdValue;
    }

    public String getZone() {
        return zone;
    }

    public void setZone(String zone) {
        this.zone = zone;
    }

    public List<PricingDetail> getPricingDetails() {
        return pricingDetails;
    }

    public void setPricingDetails(List<PricingDetail> pricingDetails) {
        this.pricingDetails = pricingDetails;
    }

    public List<ResourceAllocation> getResourceAllocations() {
        return resourceAllocations;
    }
    
    public void setResourceAllocations(List<ResourceAllocation> resourceAllocations) {
        this.resourceAllocations = resourceAllocations;
    }

    @Override
    public String toString() {
        return "Resource{" +
                "resourceId=" + resourceId +
                ", resourceType=" + resourceType +
                ", name='" + name + '\'' +
                ", status='" + status + '\'' +
                ", capacity=" + capacity +
                ", quantityOnHand=" + quantityOnHand +
                ", thresholdValue=" + thresholdValue +
                ", zone='" + zone + '\'' +
                '}';
    }
}