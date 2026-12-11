
package com.fooddelivery.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fooddelivery.dto.CartItemRequest;
import com.fooddelivery.entity.FoodOrder;
import com.fooddelivery.entity.OrderItem;
import com.fooddelivery.entity.User;
import com.fooddelivery.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // Actual food prices stored on the server
    private static final Map<String, Double> FOOD_PRICES = Map.of(
        "Veg Burger", 99.0,
        "Pizza", 199.0,
        "Paneer Biryani", 149.0,
        "French Fries", 79.0
    );

    // Place order with delivery address
    @Transactional
    public FoodOrder placeOrder(
            User user,
            List<CartItemRequest> cartItems,
            String deliveryAddress) {

        if (user == null) {
            throw new IllegalArgumentException("Customer not found");
        }

        if (cartItems == null || cartItems.isEmpty()) {
            throw new IllegalArgumentException("Cart is empty");
        }

        if (deliveryAddress == null ||
                deliveryAddress.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Delivery address is required"
            );
        }

        FoodOrder order = new FoodOrder(user, 0.0, "PLACED");

        order.setDeliveryAddress(deliveryAddress.trim());

        double totalAmount = 0.0;

        for (CartItemRequest cartItem : cartItems) {

            if (cartItem == null ||
                    cartItem.getFoodName() == null) {
                throw new IllegalArgumentException(
                    "Invalid food item"
                );
            }

            String foodName = cartItem.getFoodName();
            int quantity = cartItem.getQuantity();

            if (quantity <= 0) {
                throw new IllegalArgumentException(
                    "Invalid quantity"
                );
            }

            Double price = FOOD_PRICES.get(foodName);

            if (price == null) {
                throw new IllegalArgumentException(
                    "Invalid food item: " + foodName
                );
            }

            OrderItem item = new OrderItem();

            item.setFoodName(foodName);
            item.setPrice(price);
            item.setQuantity(quantity);

            order.addItem(item);

            totalAmount += price * quantity;
        }

        order.setTotalAmount(totalAmount);

        return orderRepository.save(order);
    }

    // Get orders of a particular customer
    public List<FoodOrder> getUserOrders(User user) {
        return orderRepository.findByUser(user);
    }

    // Update order status
    @Transactional
    public FoodOrder updateOrderStatus(
            Long orderId,
            String newStatus) {

        List<String> validStatuses = List.of(
            "PLACED",
            "CONFIRMED",
            "PREPARING",
            "OUT_FOR_DELIVERY",
            "DELIVERED"
        );

        if (newStatus == null ||
                !validStatuses.contains(newStatus)) {
            throw new IllegalArgumentException(
                "Invalid order status"
            );
        }

        FoodOrder order = orderRepository.findById(orderId)
            .orElseThrow(() ->
                new IllegalArgumentException("Order not found")
            );

        order.setStatus(newStatus);

        return orderRepository.save(order);
    }

    // Get all customer orders for admin
    public List<FoodOrder> getAllOrders() {
        return orderRepository.findAll();
    }
}
