package com.project.crms.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "RESOURCEALLOCATION")
public class ResourceAllocation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ALLOCATIONID")
    private Long allocationId;

    @ManyToOne
    @JoinColumn(name = "CLIENTID", nullable = false)
    private Client client;

    @ManyToOne
    @JoinColumn(name = "RESOURCEID", nullable = false)
    private Resource resource;

    @ManyToOne
    @JoinColumn(name = "DETAILID", nullable = false)
    private PricingDetail pricingDetail;

    @Column(name = "ALLOCATIONDATE")
    private Date allocationDate;

    @Column(name = "STATUS", length = 20)
    private String status;

    // Getters and Setters
    public Long getAllocationId() {
        return allocationId;
    }

    public void setAllocationId(Long allocationId) {
        this.allocationId = allocationId;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Resource getResource() {
        return resource;
    }

    public void setResource(Resource resource) {
        this.resource = resource;
    }

    public PricingDetail getPricingDetail() {
        return pricingDetail;
    }

    public void setPricingDetail(PricingDetail pricingDetail) {
        this.pricingDetail = pricingDetail;
    }

    public Date getAllocationDate() {
        return allocationDate;
    }

    public void setAllocationDate(Date allocationDate) {
        this.allocationDate = allocationDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}