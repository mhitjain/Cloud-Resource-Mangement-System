package com.project.crms.controller;

import com.project.crms.model.Client;
import com.project.crms.model.Payment;
import com.project.crms.model.ResourceAllocation;
import com.project.crms.model.User;
import com.project.crms.services.PaymentService;
import com.project.crms.services.PricingDetailService;
import com.project.crms.services.ResourceAllocationService;
import com.project.crms.services.ResourceService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import jakarta.servlet.http.HttpSession;
import java.util.Date;
import java.util.List;

@Controller
@SessionAttributes("user")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private ResourceAllocationService resourceAllocationService;

    @Autowired
    private ResourceService resourceService;

    @Autowired
    private PricingDetailService pricingDetailService;

    @GetMapping("/payment")
    public String showPaymentPage(@RequestParam("detailId") Long detailId, @RequestParam("resourceId") int resourceId, Model model) {
        User user = (User) model.getAttribute("user");
        if (user == null || user.getRole().getRoleId() != 4) {
            return "redirect:/login/user"; // Redirect to login if client is not in session
        }
        Client client = user.getClient();
        Payment payment = new Payment();
        payment.setClient(client);

        // Retrieve saved payment methods
        List<Payment> savedPaymentMethods = paymentService.findSavedPaymentMethodsByClient(client.getClientId());
        model.addAttribute("savedPaymentMethods", savedPaymentMethods);
        model.addAttribute("payment", payment);
        model.addAttribute("detailId", detailId);
        model.addAttribute("resourceId", resourceId);
        return "payment";
    }

    @PostMapping("/payment")
    public String handlePayment(@ModelAttribute Payment payment, @RequestParam("detailId") Long detailId, @RequestParam("resourceId") Long resourceId, HttpSession session, Model model) {
        User user = (User) model.getAttribute("user");
        if (user == null) {
            return "redirect:/login/user"; // Redirect to login if client is not in session
        }
        Client client = user.getClient();
        payment.setClient(client);
        // Retrieve CVV from the model
        // Server-side validation to ensure a payment method is provided
        if ((payment.getCardNumber() == null || payment.getCardNumber().isEmpty()) && payment.getCvv() == null) {
            model.addAttribute("error", "Please select a payment method.");
            return "payment";
        }
        String cvv = payment.getCvv();
        try {
            // Process payment with CVV
            boolean success = paymentService.processPayment(payment, cvv);
            if (success) {
                
                // Check if a new card is being used
                if (payment.getCardNumber() != null && !payment.getCardNumber().isEmpty()) {
                    paymentService.save(payment); // Save the new card details
                }

                // Allocate resource to the user
                ResourceAllocation allocation = new ResourceAllocation();
                allocation.setClient(client);
                allocation.setResource(resourceService.getResourceById(resourceId));
                allocation.setPricingDetail(pricingDetailService.findById(detailId));
                allocation.setAllocationDate(new Date());
                allocation.setStatus("Approved");
                resourceAllocationService.allocateResource(allocation);

                model.addAttribute("success", "Payment successful!");
                // Upadte status of resource to "In use"
                resourceService.updateResourceStatus(resourceId, "In use");
                return "redirect:/console";
            } else {
                model.addAttribute("error", "Payment failed. Please try again.");
                return "payment";
            }
        } catch (Exception e) {
            model.addAttribute("error", "An error occurred during payment processing. Please try again.");
            return "payment";
        }
    }
}