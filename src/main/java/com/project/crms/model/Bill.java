package com.project.crms.model;

import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "BILL")
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "BILLID")
    private Long billId;

    @Column(name = "BILLPERIODSTART")
    private Date billPeriodStart;

    @Column(name = "BILLPERIODEND")
    private Date billPeriodEnd;

    @Column(name = "TOTALAMOUNT")
    private Float totalAmount;

    @Column(name = "STATUS", length = 20)
    private String status;

    @OneToMany
    @JoinColumn(name = "BILLID")
    private List<UsageLog> usageLogs;

    // Getters and Setters
    public Long getBillId() {
        return billId;
    }

    public void setBillId(Long billId) {
        this.billId = billId;
    }

    public Date getBillPeriodStart() {
        return billPeriodStart;
    }

    public void setBillPeriodStart(Date billPeriodStart) {
        this.billPeriodStart = billPeriodStart;
    }

    public Date getBillPeriodEnd() {
        return billPeriodEnd;
    }

    public void setBillPeriodEnd(Date billPeriodEnd) {
        this.billPeriodEnd = billPeriodEnd;
    }

    public Float getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Float totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<UsageLog> getUsageLogs() {
        return usageLogs;
    }

    public void setUsageLogs(List<UsageLog> usageLogs) {
        this.usageLogs = usageLogs;
    }
}