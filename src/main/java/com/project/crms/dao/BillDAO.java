package com.project.crms.dao;

import com.project.crms.model.Bill;
import java.util.List;

public interface BillDAO {
    void save(Bill bill);
    Bill findById(int billId);
    List<Bill> findCurrentUsageBill(int clientId);
}