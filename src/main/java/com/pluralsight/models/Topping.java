package com.pluralsight.models;
import java.math.BigDecimal;

// this class represents an individual topping that can be added to a pizza
public class Topping {

    // storing the topping's name, category, and type
    private String name;
    private ToppingCategory category;
    private ToppingType type;

    // tracks how many portions of this topping are added
    private int quantity;

    public Topping(String name, ToppingCategory category, ToppingType type, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1. ");
        }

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
    // Set to update the topping quantity
    public void setQuantity(int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1.");
        }
        this.quantity = quantity;
    }
    // add one extra portion of this topping
    public void addExtraPortion() {
        quantity++;
    }

    // calculates the topping price based on its category, type, and pizza size
    public BigDecimal getPrice(PizzaSize size) {
        // regular toppings are included in the pizzas base price
        if (category == ToppingCategory.REGULAR) {
        return BigDecimal.ZERO;
    }
       // premium meat topping prices
        if (type == ToppingType.MEAT) {
            return switch (size) {
                case PERSONAL -> new BigDecimal("1.00");
                case MEDIUM -> new BigDecimal("2.00");
                case LARGE -> new BigDecimal("3.00");
            };
            }
        // premium toppings of other types do not have an assigned price yet
        return BigDecimal.ZERO;
        }
}
