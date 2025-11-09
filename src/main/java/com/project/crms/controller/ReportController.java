package com.project.crms.controller;

import com.project.crms.model.Client;
import com.project.crms.model.Resource;
import com.project.crms.model.UsageLog;
import com.project.crms.model.User;
import com.project.crms.services.ClientService;
import com.project.crms.services.ResourceService;
import com.project.crms.services.UsageLogService;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Controller
@SessionAttributes("user")
public class ReportController {

    @Autowired
    private UsageLogService usageLogService;

    @Autowired
    private ResourceService resourceService;

    @Autowired
    private ClientService clientService;

    @GetMapping("/generate-report")
    public void generateReport(@RequestParam("resourceId") Long resourceId,
                               @RequestParam("startDate") @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
                               @RequestParam("endDate") @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate,
                               HttpServletResponse response, Model model) throws DocumentException, IOException {
        
        User user = (User) model.getAttribute("user");
        if (user == null || user.getRole().getRoleId() != 4) { 
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "You are not authorized to access this resource.");
            return;
        }
        // Server-side validation for date range
        if (startDate.after(endDate)) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Start date must be less than or equal to end date.");
            return;
        }
        // Fetch the necessary data
        List<UsageLog> usageLogs = usageLogService.getUsageLogsForResourceBetweenDates(resourceId, startDate, endDate);
        // Check if usage logs are available
        if (usageLogs.isEmpty()) {
            // Set the response headers
            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition", "inline; filename=no_usage_logs.pdf");

            // Create a new document
            Document document = new Document(PageSize.A4);
            PdfWriter.getInstance(document, response.getOutputStream());
            document.open();

            // Add report heading
            addReportHeading(document);

            // Add report generation date
            addReportGenerationDate(document);

            // Add requested date range
            addRequestedDateRange(document, startDate, endDate);

            // Add no logs message
            addNoLogsMessage(document);

            document.close();
            return;
        }
        Client client = clientService.findById(usageLogs.get(0).getAllocation().getClient().getClientId());
        Resource resource = resourceService.getResourceById(resourceId);
         // Calculate total usage amount and total cost
         double totalUsageAmount = usageLogs.stream().mapToDouble(UsageLog::getUsageAmount).sum();
         double totalCost = usageLogs.stream().mapToDouble(UsageLog::getTotalCost).sum();

        // Set the response headers
        String fileName = client.getFirstName() + "-" + client.getLastName() + "-" + resource.getName() + "-UsageLogs.pdf";
        fileName = fileName.replaceAll("\\s+", "_"); // Replace spaces with underscores
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition","inline; filename=" + fileName);

        // Create a new document
        Document document = new Document(PageSize.A4);
        PdfWriter.getInstance(document, response.getOutputStream());
        document.open();
        
        addReportHeading(document);
        // Add report generation date
        addReportGenerationDate(document);

        // Add requested date range
        addRequestedDateRange(document, startDate, endDate);

        // Add client information
        addClientInformation(document, client);

        // Add resource information
        addResourceInformation(document, resource);

        // Add usage logs
        addUsageLogs(document, usageLogs);

        // Add total usage amount and total cost
        addTotalUsageAndCost(document, totalUsageAmount, totalCost);

        document.close();
    }

    private void addReportHeading(Document document) throws DocumentException {
        Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
        Paragraph paragraph = new Paragraph("Usage Report", font);
        paragraph.setAlignment(Element.ALIGN_CENTER);
        document.add(paragraph);
        document.add(Paragraph.getInstance("\n")); // Add a blank line after the heading
    }
    private void addNoLogsMessage(Document document) throws DocumentException {
        Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
        Paragraph paragraph = new Paragraph("No usage logs available for the selected date range.", font);
        paragraph.setAlignment(Element.ALIGN_CENTER);
        document.add(paragraph);
    }
    private void addReportGenerationDate(Document document) throws DocumentException {
        Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
        Paragraph paragraph = new Paragraph("Report Generation Date: " + formatDate(new Date()), font);
        paragraph.setAlignment(Element.ALIGN_RIGHT);
        document.add(paragraph);
    }

    private void addRequestedDateRange(Document document, Date startDate, Date endDate) throws DocumentException {
        Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
        Paragraph paragraph = new Paragraph("Requested Date Range: " + formatDate(startDate) + " to " + formatDate(endDate), font);
        paragraph.setAlignment(Element.ALIGN_RIGHT);
        document.add(paragraph);
    }
    private void addClientInformation(Document document, Client client) throws DocumentException {
        Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
        Paragraph paragraph = new Paragraph("Client Information", font);
        paragraph.setAlignment(Element.ALIGN_CENTER);
        document.add(paragraph);

        PdfPTable table = new PdfPTable(2);
        table.setWidthPercentage(100);
        table.setSpacingBefore(10f);
        table.setSpacingAfter(10f);

        addTableCell(table, "First Name", client.getFirstName());
        addTableCell(table, "Last Name", client.getLastName());
        addTableCell(table, "Company Name", client.getCompanyName());
        addTableCell(table, "Address", client.getStreet() + ", " + client.getCity() + ", " + client.getState());

        document.add(table);
    }

    private void addResourceInformation(Document document, Resource resource) throws DocumentException {
        Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
        Paragraph paragraph = new Paragraph("Resource Information", font);
        paragraph.setAlignment(Element.ALIGN_CENTER);
        document.add(paragraph);

        PdfPTable table = new PdfPTable(2);
        table.setWidthPercentage(100);
        table.setSpacingBefore(10f);
        table.setSpacingAfter(10f);

        addTableCell(table, "Resource Name", resource.getName());
        addTableCell(table, "Resource Type", resource.getResourceType().getTypeName());

        document.add(table);
    }

    private void addUsageLogs(Document document, List<UsageLog> usageLogs) throws DocumentException {
        Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
        Paragraph paragraph = new Paragraph("Usage Logs", font);
        paragraph.setAlignment(Element.ALIGN_CENTER);
        document.add(paragraph);

        PdfPTable table = new PdfPTable(5);
        table.setWidthPercentage(100);
        table.setSpacingBefore(10f);
        table.setSpacingAfter(10f);

        addTableHeader(table, "Resource Name");
        addTableHeader(table, "Start Time");
        addTableHeader(table, "End Time");
        addTableHeader(table, "Usage Amount");
        addTableHeader(table, "Cost");

        for (UsageLog log : usageLogs) {
            addTableCell(table, log.getAllocation().getResource().getName());
            addTableCell(table, formatDate(log.getStartTime()));
            addTableCell(table, formatDate(log.getEndTime()));
            addTableCell(table, String.valueOf(log.getUsageAmount()));
            addTableCell(table, String.valueOf(log.getTotalCost()));
        }

        document.add(table);
    }
    private void addTotalUsageAndCost(Document document, double totalUsageAmount, double totalCost) throws DocumentException {
        Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
        Paragraph paragraph = new Paragraph("Total Usage Amount: " + totalUsageAmount + " hours", font);
        paragraph.setAlignment(Element.ALIGN_RIGHT);
        document.add(paragraph);

        paragraph = new Paragraph("Total Cost: $" + totalCost, font);
        paragraph.setAlignment(Element.ALIGN_RIGHT);
        document.add(paragraph);
    }

    private void addTableHeader(PdfPTable table, String header) {
        PdfPCell cell = new PdfPCell(new Phrase(header));
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        table.addCell(cell);
    }

    private void addTableCell(PdfPTable table, String key, String value) {
        PdfPCell cell = new PdfPCell(new Phrase(key));
        table.addCell(cell);
        cell = new PdfPCell(new Phrase(value));
        table.addCell(cell);
    }

    private void addTableCell(PdfPTable table, String value) {
        PdfPCell cell = new PdfPCell(new Phrase(value));
        table.addCell(cell);
    }

    private String formatDate(Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.format(date);
    }
}
