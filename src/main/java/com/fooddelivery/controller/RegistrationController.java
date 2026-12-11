
package com.fooddelivery.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.fooddelivery.dto.RegistrationRequest;
import com.fooddelivery.entity.User;
import com.fooddelivery.service.UserService;

@Controller
public class RegistrationController {

    private final UserService userService;

    public RegistrationController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String showRegistrationPage(Model model) {
        model.addAttribute("user", new RegistrationRequest());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @ModelAttribute RegistrationRequest request, Model model) {

        User user = new User(
                request.getName(),
                request.getEmail(),
                request.getPassword(),
                request.getPhone()
        );

        String result = userService.registerUser(user);

        model.addAttribute("message", result);
        return "register";
    }
}
