package com.pluralsight.models;

import java.math.BigDecimal;

// this class represents an individual topping that can be added to a pizza
public class Topping {

    // ==================================================
    //                       FIELDS
    // ==================================================

    // storing the topping's name, category, and type
    private String name;
    private ToppingCategory category;
    private ToppingType type;

    // tracks how many portions of this topping are added
    private int quantity;

    // ==================================================
    //                    CONSTRUCTOR
    // ==================================================

    public Topping(String name, ToppingCategory category, ToppingType type, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1. ");
        }

        this.name = name;
        this.category = category;
        this.type = type;
        this.quantity = quantity;
    }

    // ==================================================
    //                GETTERS AND SETTERS
    // ==================================================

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

    // ==================================================
    //             TOPPING QUANTITY METHODS
    // ==================================================

    // add one extra portion of this topping
    public void addExtraPortion() {
        quantity++;
    }

    // ==================================================
    //                  PRICING METHODS
    // ==================================================

    // calculates the topping price based on its category, type, and pizza size
    public BigDecimal getPrice(PizzaSize size) {
        // regular toppings are included in the pizzas base price
        if (category == ToppingCategory.REGULAR) {
            return BigDecimal.ZERO;
        }
        // premium meat topping prices
        if (type == ToppingType.MEAT) {
            BigDecimal firstPortionPrice = switch (size) {
                case PERSONAL -> new BigDecimal("1.00");
                case MEDIUM -> new BigDecimal("2.00");
                case LARGE -> new BigDecimal("3.00");
            };
            BigDecimal extraPortionPrice = switch (size) {
                case PERSONAL -> new BigDecimal("0.50");
                case MEDIUM -> new BigDecimal("1.00");
                case LARGE -> new BigDecimal("1.50");
            };
            return firstPortionPrice.add(
                    extraPortionPrice.multiply(BigDecimal.valueOf(quantity - 1)));
        }
        // premium cheese topping pricing
        if (type == ToppingType.CHEESE) {
            BigDecimal firstPortionPrice = switch (size) {
                case PERSONAL -> new BigDecimal("0.75");
                case MEDIUM -> new BigDecimal("1.50");
                case LARGE -> new BigDecimal("2.25");
            };
            BigDecimal extraPortionPrice = switch (size) {
                case PERSONAL -> new BigDecimal("0.30");
                case MEDIUM -> new BigDecimal("0.60");
                case LARGE -> new BigDecimal("0.90");
            };

            return firstPortionPrice.add(extraPortionPrice.multiply(BigDecimal.valueOf(quantity - 1)));
        }
        // premium toppings of other types do not have an assigned price yet
        return BigDecimal.ZERO;
    }
}
