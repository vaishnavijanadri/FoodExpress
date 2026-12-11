
package com.fooddelivery.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

import com.fooddelivery.service.UserService;
import com.fooddelivery.entity.User;
import com.fooddelivery.repository.UserRepository;

@Controller
public class LoginController {

    private final UserService userService;
    private final UserRepository userRepository;

    public LoginController(UserService userService,
                           UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(
            @RequestParam String email,
            @RequestParam String password,
            Model model,
            HttpSession session) {

        String result = userService.loginUser(email, password);

        if (result.equals("Login successful!")) {

            User user = userRepository.findByEmail(email).orElse(null);

            session.setAttribute("loggedInUser", user);

            return "redirect:/";
        }

        model.addAttribute("message", result);

        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/login";
    }
}
