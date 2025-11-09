package com.project.crms.controller;

import com.project.crms.model.PricingDetail;
import com.project.crms.model.User;
import com.project.crms.services.PricingDetailService;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.List;

@Controller
@SessionAttributes("user")
public class PricingDetailController {

    @Autowired
    private PricingDetailService pricingDetailService;

    @GetMapping("/pricing-details")
    public String showPricingDetails(@RequestParam("resourceId") Long resourceId, Model model, HttpSession session) {

        User user = (User) model.getAttribute("user");
        if (user == null || user.getRole().getRoleId() != 4) { // Ensure the user is a resource manager
            return "redirect:/login/user"; // Redirect to login if not authenticated
        }
        List<PricingDetail> pricingDetails = pricingDetailService.findByResourceId(resourceId);
        model.addAttribute("pricingDetails", pricingDetails);
        return "pricing-details";
    }
}