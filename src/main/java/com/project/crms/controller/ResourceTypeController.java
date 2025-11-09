package com.project.crms.controller;

import com.project.crms.model.ResourceType;
import com.project.crms.model.User;
import com.project.crms.services.ResourceTypeService;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.List;

@Controller
@SessionAttributes("user")
public class ResourceTypeController {

    @Autowired
    private ResourceTypeService resourceTypeService;

    @GetMapping("/resource-types")
    public String showResourceTypes(Model model, HttpSession session) {

        User user = (User) model.getAttribute("user");
        if (user == null || user.getRole().getRoleId() != 4) { // Ensure the user is a resource manager
            return "redirect:/login/user"; // Redirect to login if not authenticated
        }

        List<ResourceType> resourceTypes = resourceTypeService.getAllResourceTypes();
        model.addAttribute("resourceTypes", resourceTypes);
        return "resource-types";
    }
}