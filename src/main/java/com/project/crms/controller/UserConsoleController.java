package com.project.crms.controller;

import com.project.crms.model.Resource;
import com.project.crms.model.ResourceType;
import com.project.crms.model.UsageLog;
import com.project.crms.model.User;
import com.project.crms.services.ResourceService;
import com.project.crms.services.ResourceTypeService;
import com.project.crms.services.UsageLogService;
import com.project.crms.services.ResourceAllocationService;
import jakarta.servlet.http.HttpSession;
import com.project.crms.model.ResourceAllocation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@SessionAttributes("user")
public class UserConsoleController {

    @Autowired
    private ResourceService resourceService;

    @Autowired
    private ResourceTypeService resourceTypeService;

    @Autowired
    private UsageLogService usageLogService;

    @Autowired
    private ResourceAllocationService resourceAllocationService;

    @GetMapping("/console")
    public String showUserConsole(Model model, HttpSession session, @RequestParam(defaultValue = "1") int page, 
    @RequestParam(defaultValue = "10") int size) {
        // Fetch active resources for the user
        User user = (User) model.getAttribute("user");
        if (user == null || user.getRole().getRoleId() != 4) { // Ensure the user is a User
            return "redirect:/login/user"; // Redirect to login if not authenticated
        }
        System.out.println("UserConsoleController: showUserConsole: user: " + user.getUsername());
        model.addAttribute("username", user.getUsername());
        List<Resource> activeResources = resourceService.getActiveResourcesForUser(user.getUsername());
        model.addAttribute("activeResources", activeResources);

        List<ResourceAllocation> resourceAllocations = resourceAllocationService.getResourceAllocationsForUser(user.getUsername());
        model.addAttribute("resourceAllocations", resourceAllocations);

        // Fetch all resource types
        List<ResourceType> resourceTypes = resourceTypeService.getAllResourceTypes();
        model.addAttribute("resourceTypes", resourceTypes);

        // Fetch usage logs for the user and sort them in descending order by end time
        List<UsageLog> usageLogs = usageLogService.getUsageLogsForUserSortedByEndTime(user.getUsername(), page, size);
        model.addAttribute("usageLogs", usageLogs);

        long totalLogs = usageLogService.getUsageLogsForUser(user.getUsername()).size();
        int totalPages = (int) Math.ceil((double) totalLogs / size);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);

        // Determine the status of each resource based on usage logs
        Map<Long, Map<String, Object>> resourceStatusMap = new HashMap<>();
        for (Resource resource : activeResources) {
            Map<String, Object> statusInfo = new HashMap<>();
            ResourceAllocation allocation = resourceAllocationService.findActiveAllocationByResourceId(resource.getResourceId());
            if (allocation != null) {
                UsageLog activeLog = usageLogService.findActiveUsageLog(allocation.getAllocationId());
                if (activeLog != null) {
                    statusInfo.put("status", "in-use");
                    statusInfo.put("allocationId", activeLog.getAllocation().getAllocationId());
                } else {
                    statusInfo.put("status", "available");
                    statusInfo.put("allocationId", allocation.getAllocationId());
                }
            } else {
                statusInfo.put("status", "available");
                statusInfo.put("allocationId", null);
            }
            resourceStatusMap.put(resource.getResourceId(), statusInfo);
        }
        model.addAttribute("resourceStatusMap", resourceStatusMap);
        System.out.println("UserConsoleController: showUserConsole: resourceStatusMap: " + resourceStatusMap);
        return "console";
    }
    
    @PostMapping("/release-resource")
    public String releaseResource(@RequestParam("resourceId") Long resourceId, @RequestParam("allocationId") long allocationId, Model model) {
        User user = (User) model.getAttribute("user");
        if (user == null || user.getRole().getRoleId() != 4) { // Ensure the user is a User
            return "redirect:/login/user"; // Redirect to login if not authenticated
        }
        try {
            // Update resource status to "available"
            resourceService.updateResourceStatus(resourceId, "Active");

            // Update resource allocation status to "expired"
            ResourceAllocation allocation = resourceAllocationService.findAllocationByAllocationId(allocationId);
            allocation.setStatus("expired");
            resourceAllocationService.updateResourceAllocation(allocation);

            System.out.println("Released resource with resourceId " + resourceId + " and updated allocation status to expired.");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/console";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // Invalidate the session
        return "redirect:/login/user"; // Redirect to login page
    }
}