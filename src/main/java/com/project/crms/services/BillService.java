package com.project.crms.services;

import com.project.crms.model.Bill;
import java.util.List;

public interface BillService {
    Bill generateFinalBill(int clientId);
    List<Bill> getCurrentUsageBill(int clientId);
    void generateBillPdf(Bill bill);
}