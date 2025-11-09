package com.project.crms.controller;

import com.project.crms.model.Client;
import com.project.crms.model.StateRegionMapping;
import com.project.crms.model.User;
import com.project.crms.services.ClientService;
import com.project.crms.services.StateRegionMappingService;
import com.project.crms.services.UserService;
import jakarta.servlet.http.HttpSession;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.validation.annotation.Validated;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.WebDataBinder;

import org.springframework.web.util.HtmlUtils;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

@Controller
@SessionAttributes("user")
@Validated
public class LoginController {

    @Autowired
    private UserService userService;

    @Autowired
    private ClientService clientService;

    @Autowired
    private StateRegionMappingService stateRegionMappingService;

    @InitBinder
    protected void initBinder(WebDataBinder binder) {
        binder.setDisallowedFields("passwordConfirm");
    }

    @GetMapping("/index")
    public String showIndex() {
        return "index";
    }

    @GetMapping("/login/user")
    public String showUserLogin(Model model) {
        model.addAttribute("user", new User());
        return "login-user";
    }

    @PostMapping("/login/user")
    public String handleLogin(@RequestParam @NotEmpty @Size(min = 3, max = 50) String username, 
                              @RequestParam @NotEmpty @Size(min = 6, max = 50) String password, 
                              Model model, HttpSession session) {
        // Sanitize input
        username = HtmlUtils.htmlEscape(username);
        password = HtmlUtils.htmlEscape(password);

        User user = userService.authenticate(username, password);
        if (user != null && user.getRole().getRoleId() == 4) { // Role ID 4 for User
            model.addAttribute("user", user);
            return "redirect:/console";
        } else {
            model.addAttribute("error", "Invalid credentials");
            return "login-user";
        }
    }

    // Show first page of signup form
    @GetMapping("/signup")
    public String showSignupPage(Model model) {
        model.addAttribute("user", new User());
        return "signup";
    }

    // Handle first page of signup form
    @PostMapping("/signup")
    public String handleSignup(@ModelAttribute @Valid User user, BindingResult result, 
                               @RequestParam("passwordConfirm") String passwordConfirm, 
                               Model model) {
        if (result.hasErrors()) {
            return "signup";
        }

        // Sanitize input
        user.setUsername(HtmlUtils.htmlEscape(user.getUsername()));
        user.setPassword(HtmlUtils.htmlEscape(user.getPassword()));

        // Validate password confirmation
        if (!user.getPassword().equals(passwordConfirm)) {
            model.addAttribute("error", "Passwords do not match");
            return "signup";
        }

        model.addAttribute("user", user); // This will store the user in the session
        return "redirect:/signup-client";
    }

    // Show second page of signup form
    @GetMapping("/signup-client")
    public String showSignupClientPage(Model model) {
        if (!model.containsAttribute("user")) {
            return "redirect:/signup"; // Redirect back to signup if user is not present
        }
        model.addAttribute("client", new Client());
        List<StateRegionMapping> states = stateRegionMappingService.getAllStates();
        model.addAttribute("states", states);
        return "signup-client";
    }

    // Handle second page of signup form
    @PostMapping("/signup-client")
    public String handleSignupClient(@ModelAttribute @Valid Client client, BindingResult result, Model model) {
        if (result.hasErrors()) {
            List<StateRegionMapping> states = stateRegionMappingService.getAllStates();
            model.addAttribute("states", states);
            return "signup-client";
        }

        User user = (User) model.getAttribute("user"); // This will retrieve the user from the session
        if (user != null) { // Save the client first
            user.setClient(client);
            userService.registerUser(user);
            client.setUser(user);
            clientService.save(client);
            model.addAttribute("success", "User registered successfully!");
            return "redirect:/login/user";
        } else {
            model.addAttribute("error", "User registration failed. Please try again.");
            model.addAttribute("client", client); // Ensure client is added back to the model
            List<StateRegionMapping> states = stateRegionMappingService.getAllStates();
            model.addAttribute("states", states);
            return "signup-client";
        }
    }

    @GetMapping("/login/admin")
    public String showAdminLogin(Model model) {
        model.addAttribute("user", new User());
        return "login-admin";
    }

    @PostMapping("/login/admin")
    public String loginAdmin(@RequestParam("username") @NotEmpty @Size(min = 3, max = 50) String username, 
                             @RequestParam("password") @NotEmpty @Size(min = 6, max = 50) String password, 
                             Model model, HttpSession session) {
        // Sanitize input
        username = HtmlUtils.htmlEscape(username);
        password = HtmlUtils.htmlEscape(password);

        User user = userService.authenticate(username, password);
        if (user != null && user.getRole().getRoleId() == 1) { // Role ID 1 for Admin
            model.addAttribute("user", user);
            return "redirect:/admin";
        } else {
            model.addAttribute("error", "Invalid credentials");
            return "login-admin";
        }
    }

    @GetMapping("/login/resource-manager")
    public String showResourceManagerLogin(Model model) {
        model.addAttribute("user", new User());
        return "login-resource-manager";
    }

    @PostMapping("/login/resource-manager")
    public String loginResourceManager(@RequestParam("username") @NotEmpty @Size(min = 3, max = 50) String username, 
                                       @RequestParam("password") @NotEmpty @Size(min = 6, max = 50) String password, 
                                       Model model, HttpSession session) {
        // Sanitize input
        username = HtmlUtils.htmlEscape(username);
        password = HtmlUtils.htmlEscape(password);

        User user = userService.authenticate(username, password);
        if (user != null && user.getRole().getRoleId() == 3) { // Role ID 3 for Resource Manager
            model.addAttribute("user", user);
            return "redirect:/resource-manager";
        } else {
            model.addAttribute("error", "Invalid credentials");
            return "login-resource-manager";
        }
    }

    @GetMapping("/login/regional-manager")
    public String showRegionalManagerLogin(Model model) {
        model.addAttribute("user", new User());
        return "login-regional-manager";
    }

    @PostMapping("/login/regional-manager")
    public String loginRegionalManager(@RequestParam("username") @NotEmpty @Size(min = 3, max = 50) String username, 
                                       @RequestParam("password") @NotEmpty @Size(min = 6, max = 50) String password, 
                                       Model model, HttpSession session) {
        // Sanitize input
        username = HtmlUtils.htmlEscape(username);
        password = HtmlUtils.htmlEscape(password);

        User user = userService.authenticate(username, password);
        if (user != null && user.getRole().getRoleId() == 2) { // Role ID 2 for Regional Manager
            model.addAttribute("user", user);
            return "redirect:/regional-manager";
        } else {
            model.addAttribute("error", "Invalid credentials");
            return "login-regional-manager";
        }
    }
}