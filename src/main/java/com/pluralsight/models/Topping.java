package com.pluralsight.models;

// this class represents an individual topping that can be added to a pizza

import java.math.BigDecimal;

public class Topping {

    // storing the topping's name, category, and type
    private String name;
    private ToppingCategory category;
    private ToppingType type;

    // tracks how many portions of this topping are added
    private int quantity;

    public Topping(String name, ToppingCategory category, ToppingType type, int quantity) {
        this.name = name;
        this.category = category;
        this.type = type;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ToppingCategory getCategory() {
        return category;
    }

    public void setCategory(ToppingCategory category) {
        this.category = category;
    }

    public ToppingType getType() {
        return type;
    }

    public void setType(ToppingType type) {
        this.type = type;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // returning topping price based on pizza size
    public BigDecimal getPrice(PizzaSize size) {
        return BigDecimal.ZERO;
    }
}
