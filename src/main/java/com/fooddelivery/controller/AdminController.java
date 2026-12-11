
package com.fooddelivery.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.fooddelivery.entity.FoodOrder;
import com.fooddelivery.service.OrderService;

import jakarta.servlet.http.HttpSession;

import java.util.List;

@Controller
public class AdminController {

    private final OrderService orderService;

    public AdminController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Display all customer orders
    @GetMapping("/admin/orders")
    public String viewAllOrders(HttpSession session, Model model) {

        Boolean isAdmin = (Boolean) session.getAttribute("isAdmin");

        if (isAdmin == null || !isAdmin) {
            return "redirect:/admin/login";
        }

        List<FoodOrder> orders = orderService.getAllOrders();

        model.addAttribute("orders", orders);

        return "admin-orders";
    }

    // Update order status
    @PostMapping("/admin/update-status")
    public String updateOrderStatus(
            @RequestParam Long orderId,
            @RequestParam String status,
            HttpSession session) {

        Boolean isAdmin = (Boolean) session.getAttribute("isAdmin");

        if (isAdmin == null || !isAdmin) {
            return "redirect:/admin/login";
        }

        orderService.updateOrderStatus(orderId, status);

        return "redirect:/admin/orders";
    }
}
