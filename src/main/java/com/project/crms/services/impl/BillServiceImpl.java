package com.project.crms.services.impl;

import com.project.crms.dao.BillDAO;
import com.project.crms.model.Bill;
import com.project.crms.services.BillService;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

@Service
public class BillServiceImpl implements BillService {

    @Autowired
    private BillDAO billDAO;

    @Override
    public Bill generateFinalBill(int clientId) {
        // Implement logic to generate final bill
        return null;
    }

    @Override
    public List<Bill> getCurrentUsageBill(int clientId) {
        return billDAO.findCurrentUsageBill(clientId);
    }

    @Override
    public void generateBillPdf(Bill bill) {
        Document document = new Document();
        try {
            PdfWriter.getInstance(document, new FileOutputStream("Bill_" + bill.getBillId() + ".pdf"));
            document.open();
            document.add(new Paragraph("Bill ID: " + bill.getBillId()));
            document.add(new Paragraph("Total Amount: " + bill.getTotalAmount()));
            document.add(new Paragraph("Status: " + bill.getStatus()));
            // Add more details as needed
            document.close();
        } catch (DocumentException | IOException e) {
            e.printStackTrace();
        }
    }
}