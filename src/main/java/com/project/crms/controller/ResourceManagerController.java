package com.project.crms.controller;

import com.project.crms.model.PricingDetail;
import com.project.crms.model.Resource;
import com.project.crms.model.ResourceType;
import com.project.crms.services.PricingDetailService;
import com.project.crms.services.ResourceService;
import com.project.crms.services.ResourceTypeService;
import com.project.crms.model.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.List;

@Controller
@SessionAttributes("user")
public class ResourceManagerController {

    @Autowired
    private ResourceTypeService resourceTypeService;

    @Autowired
    private ResourceService resourceService;

    @Autowired
    private PricingDetailService pricingDetailService;

    @GetMapping("/resource-manager")
    public String showResourceManagerConsole(Model model, HttpSession session) {
        User user = (User) model.getAttribute("user");
        if (user == null || user.getRole().getRoleId() != 3) { // Ensure the user is a resource manager
            return "redirect:/login/resource-manager"; // Redirect to login if not authenticated or not a resource manager
        }
        model.addAttribute("username", user.getUsername());

        List<ResourceType> resourceTypes = resourceTypeService.getAllResourceTypes();
        model.addAttribute("resourceTypes", resourceTypes);

        List<Resource> resources = resourceService.getAllResources();
        model.addAttribute("resources", resources);

        List<PricingDetail> pricingDetails = pricingDetailService.getAllPricingDetails();
        model.addAttribute("pricingDetails", pricingDetails);

        return "resource-manager-console";
    }

    @PostMapping("/resource-manager/add-resource-type")
    public String addResourceType(@RequestParam("resourceTypeName") String resourceTypeName,@RequestParam("description") String description, Model model) {

        User user = (User) model.getAttribute("user");
        if (user == null || user.getRole().getRoleId() != 3) { // Ensure the user is a resource manager
            return "redirect:/login/resource-manager"; // Redirect to login if not authenticated or not a resource manager
        }

        try {
            resourceTypeService.addResourceType(resourceTypeName, description);
            model.addAttribute("success", "Resource Type added successfully!");
        } catch (Exception e) {
            model.addAttribute("error", "Failed to add Resource Type. Please try again.");
        }
        return showResourceManagerConsole(model, null); // Return the same view
    }

    @PostMapping("/resource-manager/add-resource")
    public String addResource(@RequestParam("resourceName") String resourceName, @RequestParam("resourceTypeId") int resourceTypeId, @RequestParam("status") String status, @RequestParam("capacity") int capacity, @RequestParam("quantityOnHand") int quantityOnHand, @RequestParam("thresholdValue") int thresholdValue, @RequestParam("zone") String zone, Model model) {

        User user = (User) model.getAttribute("user");
        
        if (user == null || user.getRole().getRoleId() != 3) { // Ensure the user is a resource manager
            return "redirect:/login/resource-manager"; // Redirect to login if not authenticated or not a resource manager
        }

        try {
            resourceService.addResource(resourceName, resourceTypeId, status, capacity, quantityOnHand, thresholdValue, zone);
            model.addAttribute("success", "Resource added successfully!");
        } catch (Exception e) {
            model.addAttribute("error", "Failed to add Resource. Please try again.");
        }
        return showResourceManagerConsole(model, null); // Return the same view
    }

    @PostMapping("/resource-manager/add-pricing-detail")
    public String addPricingDetail(@RequestParam("resourceName")String resourceName, @RequestParam("price") Double price,@RequestParam("description") String desc, Model model ) {
        User user = (User) model.getAttribute("user");

        if (user == null || user.getRole().getRoleId() != 3) { // Ensure the user is a resource manager
            return "redirect:/login/resource-manager"; // Redirect to login if not authenticated or not a resource manager
        }

        try {
            Resource resource = resourceService.getResourceByName(resourceName);
            pricingDetailService.addPricingDetail(resource.getResourceId(), price, desc );
            model.addAttribute("success", "Pricing Detail added successfully!");
        } catch (Exception e) {
            model.addAttribute("error", "Failed to add Pricing Detail. Please try again.");
        }
        return showResourceManagerConsole(model, null); // Return the same view
    }
}