
package com.fooddelivery.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String foodName;

    private double price;

    private int quantity;

    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    private FoodOrder foodOrder;

    public OrderItem() {
    }

    public OrderItem(String foodName, double price,
                     int quantity, FoodOrder foodOrder) {
        this.foodName = foodName;
        this.price = price;
        this.quantity = quantity;
        this.foodOrder = foodOrder;
    }

    public Long getId() {
        return id;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public FoodOrder getFoodOrder() {
        return foodOrder;
    }

    public void setFoodOrder(FoodOrder foodOrder) {
        this.foodOrder = foodOrder;
    }
}
