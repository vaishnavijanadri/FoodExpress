
package com.fooddelivery.dto;

public class CartItemRequest {

    private String foodName;
    private int quantity;

    public CartItemRequest() {
    }

    public CartItemRequest(String foodName, int quantity) {
        this.foodName = foodName;
        this.quantity = quantity;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
