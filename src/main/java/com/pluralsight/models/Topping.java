package com.pluralsight.models;

import java.math.BigDecimal;

// this class represents an individual topping that can be added to a pizza
public class Topping {

    // ==================================================
    //                       FIELDS
    // ==================================================

    // storing the topping's name, category, and type
    private String name;
    private String category;
    private String type;

    // tracks how many portions of this topping are added
    private int quantity;

    // ==================================================
    //                    CONSTRUCTOR
    // ==================================================

    public Topping(String name, String category, String type, int quantity) {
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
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
    public BigDecimal getPrice(String size) {
        // regular toppings are included in the pizzas base price
        if (ToppingCategory.REGULAR.equals(category)) {
            return BigDecimal.ZERO;
        }
        // premium meat topping prices
        if (ToppingType.MEAT.equals(type)) {

            // regular toppings are included in the pizza's base price
            BigDecimal firstPortionPrice;
            BigDecimal extraPortionPrice;

            // premium meat topping prices
            if (PizzaSize.PERSONAL.equals(size)) {
                firstPortionPrice = new BigDecimal("1.00");
                extraPortionPrice = new BigDecimal("0.50");
            } else if (PizzaSize.MEDIUM.equals(size)) {
                firstPortionPrice = new BigDecimal("2.00");
                extraPortionPrice = new BigDecimal("1.00");
            } else if (PizzaSize.LARGE.equals(size)) {
                firstPortionPrice = new BigDecimal("3.00");
                extraPortionPrice = new BigDecimal("1.50");
            } else {
                throw new IllegalArgumentException("Invalid pizza size");
            }
            return firstPortionPrice.add(
                    extraPortionPrice.multiply(BigDecimal.valueOf(quantity - 1)));
        }
        // premium cheese topping prices
        if (ToppingType.CHEESE.equals(type)) {

            BigDecimal firstPortionPrice;
            BigDecimal extraPortionPrice;

            if (PizzaSize.PERSONAL.equals(size)) {
                firstPortionPrice = new BigDecimal("0.75");
                extraPortionPrice = new BigDecimal("0.30");
            } else if (PizzaSize.MEDIUM.equals(size)) {
                firstPortionPrice = new BigDecimal("1.50");
                extraPortionPrice = new BigDecimal("0.60");
            } else if (PizzaSize.LARGE.equals(size)) {
                firstPortionPrice = new BigDecimal("2.25");
                extraPortionPrice = new BigDecimal("0.90");
            } else {
                throw new IllegalArgumentException("Invalid pizza size");
            }
            return firstPortionPrice.add(
                    extraPortionPrice.multiply(BigDecimal.valueOf(quantity - 1))
            );
        }
        //other premium topping types have no assigned price
        return BigDecimal.ZERO;
    }
}
