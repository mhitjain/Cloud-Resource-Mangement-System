package com.project.crms.controller;

import com.project.crms.model.ResourceAllocation;
import com.project.crms.model.UsageLog;
import com.project.crms.services.ResourceAllocationService;
import com.project.crms.services.UsageLogService;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@SessionAttributes("user")
public class UsageController {

    @Autowired
    private UsageLogService usageLogService;

    @Autowired
    private ResourceAllocationService resourceAllocationService;

    // Start resource usage
    @PostMapping("/start-usage")
    public String startUsage(@RequestParam("resourceId") long resourceId, @RequestParam("allocationId") long allocationId, Model model) {
        try {
            usageLogService.startUsageLog(allocationId, new Date());
            System.out.println("Started usage for resourceId " + resourceId);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/console";
    }

    // Stop resource usage
    @PostMapping("/stop-usage")
    public String stopUsage(@RequestParam("resourceId") long resourceId, @RequestParam("allocationId") long allocationId, Model model) {
        try {
            System.out.println("UsageController: stopUsage: resourceId: " + resourceId);
            Date endTime = new Date();
            UsageLog activeLog = usageLogService.findActiveUsageLog(allocationId);
            if (activeLog != null) {
                double usageAmount = calculateUsageAmount(activeLog.getStartTime(), endTime);
                double totalCost = calculateTotalCost(usageAmount, allocationId);
                usageLogService.stopUsageLog(allocationId, endTime, (float) usageAmount, (float) totalCost);
                System.out.println("Stopped usage for resourceId " + resourceId);
            } else {
                System.out.println("No active usage log found for allocationId " + allocationId);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/console";
    }

    private double calculateUsageAmount(Date startTime, Date endTime) {
        // Calculate usage amount based on start and end time
        long durationInMillis = endTime.getTime() - startTime.getTime();
        double durationInHours = durationInMillis / (1000.0 * 60 * 60);
        return durationInHours;
    }

    private double calculateTotalCost(double usageAmount, long allocationId) {
        // Fetch the cost per hour from the PricingDetail associated with the ResourceAllocation
        ResourceAllocation allocation = resourceAllocationService.findAllocationByAllocationId(allocationId);
        double costPerHour = allocation.getPricingDetail().getUnitPrice();
        return usageAmount * costPerHour;
    }
}