package com.project.crms.model;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "USAGELOG")
public class UsageLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "LOGID")
    private Long logId;

    @ManyToOne
    @JoinColumn(name = "ALLOCATIONID", nullable = false)
    private ResourceAllocation allocation;

    @Column(name = "STARTTIME")
    private Timestamp startTime;

    @Column(name = "ENDTIME")
    private Timestamp endTime;

    @Column(name = "USAGEAMOUNT")
    private Float usageAmount;

    @Column(name = "TOTALCOST")
    private Float totalCost;


    // Getters and Setters
    public Long getLogId() {
        return logId;
    }

    public void setLogId(Long logId) {
        this.logId = logId;
    }

    public ResourceAllocation getAllocation() {
        return allocation;
    }

    public void setAllocation(ResourceAllocation allocation) {
        this.allocation = allocation;
    }

    public Timestamp getStartTime() {
        return startTime;
    }

    public void setStartTime(Timestamp startTime) {
        this.startTime = startTime;
    }

    public Timestamp getEndTime() {
        return endTime;
    }

    public void setEndTime(Timestamp endTime) {
        this.endTime = endTime;
    }

    public Float getUsageAmount() {
        return usageAmount;
    }

    public void setUsageAmount(Float usageAmount) {
        this.usageAmount = usageAmount;
    }

    public Float getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(Float totalCost) {
        this.totalCost = totalCost;
    }

    @Override
    public String toString() {
        return "UsageLog{" +
                "logId=" + logId +
                ", allocation=" + allocation +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", usageAmount=" + usageAmount +
                ", totalCost=" + totalCost +
                '}';
    }
}