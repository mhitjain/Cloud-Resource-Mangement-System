package com.project.crms.controller;

import com.project.crms.model.Region;
import com.project.crms.model.User;
import com.project.crms.services.RegionService;
import com.project.crms.services.StateRegionMappingService;
import com.project.crms.services.UserService;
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
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private RegionService regionService;

    @Autowired
    private StateRegionMappingService stateRegionMappingService;

    @GetMapping("/admin")
    public String showAdminConsole(Model model, HttpSession session) {
        User user = (User) model.getAttribute("user");
        if (user == null || user.getRole().getRoleId() != 1) { // Ensure the user is an Admin
            return "redirect:/login/admin"; // Redirect to login if not authenticated
        }

        model.addAttribute("username", user.getUsername());

        List<Region> regions = regionService.getAllRegions();
        model.addAttribute("regions", regions);

        return "admin-console";
    }

    @PostMapping("/admin/add-regional-manager")
    public String addRegionalManager(@RequestParam("username") String username, @RequestParam("password") String password, Model model) {
        User user = (User) model.getAttribute("user");
        if (user == null || user.getRole().getRoleId() != 1) { // Ensure the user is an Admin
            return "redirect:/login/admin"; // Redirect to login if not authenticated
        }
        try {
            userService.addUser(username, password, 2); // Role ID 2 for Regional Manager
            model.addAttribute("success", "Regional Manager added successfully!");
        } catch (Exception e) {
            model.addAttribute("error", "Failed to add Regional Manager. Please try again.");
        }
        return showAdminConsole(model, null); // Return the same view
    }

    @PostMapping("/admin/add-resource-manager")
    public String addResourceManager(@RequestParam("username") String username, @RequestParam("password") String password, Model model) {
        User user = (User) model.getAttribute("user");
        if (user == null || user.getRole().getRoleId() != 1) { // Ensure the user is an Admin
            return "redirect:/login/admin"; // Redirect to login if not authenticated
        }
        try {
            userService.addUser(username, password, 3); // Role ID 3 for Resource Manager
            model.addAttribute("success", "Resource Manager added successfully!");
        } catch (Exception e) {
            model.addAttribute("error", "Failed to add Resource Manager. Please try again.");
        }
        return showAdminConsole(model, null); // Return the same view
    }

    @PostMapping("/admin/add-region")
    public String addRegion(@RequestParam("regionName") String regionName, Model model) {
        User user = (User) model.getAttribute("user");
        if (user == null || user.getRole().getRoleId() != 1) { // Ensure the user is an Admin
            return "redirect:/login/admin"; // Redirect to login if not authenticated
        }
        try {
            regionService.addRegion(regionName);
            model.addAttribute("success", "Region added successfully!");
        } catch (Exception e) {
            model.addAttribute("error", "Failed to add Region. Please try again.");
        }
        return showAdminConsole(model, null); // Return the same view
    }

    @PostMapping("/admin/add-state")
    public String addState(@RequestParam("regionId") int regionId, @RequestParam("stateName") String stateName, Model model) {
        User user = (User) model.getAttribute("user");
        if (user == null || user.getRole().getRoleId() != 1) { // Ensure the user is an Admin
            return "redirect:/login/admin"; // Redirect to login if not authenticated
        }
        try {
            stateRegionMappingService.addStateRegionMapping(regionId, stateName);
            model.addAttribute("success", "State added successfully!");
        } catch (Exception e) {
            model.addAttribute("error", "Failed to add State. Please try again.");
        }
        return showAdminConsole(model, null); // Return the same view
    }
    @PostMapping("/admin/delete-user")
    public String deleteUser(@RequestParam("username") String username, Model model) {
        User user = (User) model.getAttribute("user");
        if (user == null) {
            return "redirect:/login/admin"; // Redirect to login if not authenticated
        }
        try {
            userService.deleteUser(username);
            model.addAttribute("success", "User deleted successfully!");
        } catch (Exception e) {
            model.addAttribute("error", "Failed to delete user. Please try again.");
        }
        return showAdminConsole(model, null); // Return the same view
    }
}