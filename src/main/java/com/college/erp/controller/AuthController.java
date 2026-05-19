package com.college.erp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * AUTH CONTROLLER
 * Login page handle karta hai
 */
@Controller
public class AuthController {

    @GetMapping("/login")
    public String loginPage(
            @RequestParam(required = false) String error,
            @RequestParam(required = false) String logout,
            Model model) {

        if (error != null)  model.addAttribute("error", "❌ Wrong username or password!");
        if (logout != null) model.addAttribute("message", "✅ Logged out successfully.");
        return "login"; // → templates/login.html
    }

    @GetMapping("/")
    public String root() {
        return "redirect:/login";
    }
}
