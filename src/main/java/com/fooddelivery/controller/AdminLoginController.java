
package com.fooddelivery.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class AdminLoginController {

    @Value("${admin.username}")
    private String adminUsername;

    @Value("${admin.password}")
    private String adminPassword;

    // Display admin login page
    @GetMapping("/admin/login")
    public String showAdminLogin() {
        return "admin-login";
    }

    // Validate admin credentials
    @PostMapping("/admin/login")
    public String adminLogin(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            Model model) {

        if (adminUsername.equals(username)
                && adminPassword.equals(password)) {

            session.setAttribute("isAdmin", true);

            return "redirect:/admin/orders";
        }

        model.addAttribute("message", "Invalid admin username or password!");

        return "admin-login";
    }

    // Admin logout
    @GetMapping("/admin/logout")
    public String adminLogout(HttpSession session) {

        session.invalidate();

        return "redirect:/admin/login";
    }
}
