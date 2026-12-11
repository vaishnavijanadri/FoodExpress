
package com.fooddelivery.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.fooddelivery.dto.CartItemRequest;
import com.fooddelivery.entity.FoodOrder;
import com.fooddelivery.entity.User;
import com.fooddelivery.service.OrderService;

import jakarta.servlet.http.HttpSession;

@Controller
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Display checkout page
    @GetMapping("/checkout")
    public String showCheckout(HttpSession session) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        return "checkout";
    }

    // Place customer order
    @PostMapping("/place-order")
    public String placeOrder(
            @RequestParam("cartItemsJson") String cartItemsJson,
            @RequestParam("deliveryAddress") String deliveryAddress,
            HttpSession session,
            Model model) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        try {

            // Convert cart JSON into Java objects
            ObjectMapper mapper = new ObjectMapper();

            List<CartItemRequest> cartItems = mapper.readValue(
                cartItemsJson,
                new TypeReference<List<CartItemRequest>>() {}
            );

            // Save order with delivery address
            FoodOrder order = orderService.placeOrder(
                user,
                cartItems,
                deliveryAddress
            );

            model.addAttribute("order", order);

            return "order-success";

        } catch (Exception e) {

            model.addAttribute(
                "message",
                "Unable to place order: " + e.getMessage()
            );

            return "checkout";
        }
    }

    // Display customer's orders
    @GetMapping("/orders")
    public String viewOrders(HttpSession session, Model model) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        List<FoodOrder> orders = orderService.getUserOrders(user);

        model.addAttribute("orders", orders);

        return "orders";
    }
}
