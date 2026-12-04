package com.pluralsight.models;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


// Representation of customers customized pizza order
public class Pizza extends Menu {

    // ==================================================
    //                    FIELDS
    // ==================================================

    // Stores pizza size, crust and stuffed crust selection
    private String size;
    private CrustType crustType;
    private boolean stuffedCrust;

    // Stores the topping and sauce selected for this pizza order
    private List<Topping> toppings = new ArrayList<>();
    private List<Sauce> sauces = new ArrayList<>();
    private List<String> sides = new ArrayList<>();

    // ==================================================
    //                  CONSTRUCTOR
    // ==================================================

    // creates pizza with its selected size, crust, and stuffed crust option
    public Pizza(String size, CrustType crustType, boolean stuffedCrust) {
        this.size = size;
        this.crustType = crustType;
        this.stuffedCrust = stuffedCrust;
    }

    // ==================================================
    //              GETTERS AND SETTERS
    // ==================================================

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public CrustType getCrustType() {
        return crustType;
    }

    public void setCrustType(CrustType crustType) {
        this.crustType = crustType;
    }

    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }

    // ==================================================
    //             PIZZA CUSTOMIZATION
    // ==================================================

    public List<Topping> getToppings() {
        return toppings;
    }

    // adding toppings to pizza
    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public List<Sauce> getSauces() {
        return sauces;
    }

    // adding sauces to pizza
    public void addSauce(Sauce sauce) {
        sauces.add(sauce);
    }

    // returns the selected sides
    public List<String> getSides() {
        return sides;
    }

    // adds side to the pizza
    public void addSide(String side) {
        sides.add(side);
    }

    // ==================================================
    //                PRICING METHODS
    // ==================================================

    // returns the base price determined by pizza size
    public BigDecimal getBasePrice() {

        if (PizzaSize.PERSONAL.equals(size)) {
            return new BigDecimal("8.50");
        } else if (PizzaSize.MEDIUM.equals(size)) {
            return new BigDecimal("12.00");
        } else if (PizzaSize.LARGE.equals(size)) {
            return new BigDecimal("16.50");
        } else {
            throw new IllegalArgumentException("Invalid pizza size");

        }

    }

    // calculates the complete pizza price, including premium toppings
    @Override
    public BigDecimal getPrice() {
        // start with pizza base price
        BigDecimal total = getBasePrice();

        // add the price of every topping
        for (Topping topping : toppings) {
            total = total.add(topping.getPrice(size));
        }
        // return the final pizza price
        return total;
    }

    // ==================================================
    //                DISPLAY METHODS
    // ==================================================

    // creates a readable description of the customer's pizza
    public String displayDetails() {
        StringBuilder details = new StringBuilder();

        details.append("\uD83C\uDF55 Pizza\n");
        details.append("Size: ").append(size).append("\n");
        details.append("Crust: ").append(crustType).append("\n");
        details.append("Stuffed Crust: ").append(stuffedCrust ? "Yes" : "No").append("\n");

        // display all selected toppings
        details.append("Toppings: ");

        if (toppings.isEmpty()) {
            details.append("None");
        } else {
            for (int i = 0; i < toppings.size(); i++) {
                Topping topping = toppings.get(i);

                details.append(topping.getName());

                // show the quantity when more than one portion is selected
                if (topping.getQuantity() > 1) {
                    details.append(" x").append(topping.getQuantity());
                }
                if (i < toppings.size() - 1) {
                    details.append(",");
                }
            }
        }
        details.append("\n");

        // display all selected sauces
        details.append("Sauces: ");
        if (sauces.isEmpty()) {
            details.append("None");
        } else {
            for (int i = 0; i < sauces.size(); i++) {
                details.append(sauces.get(i));
                if (i < sauces.size() - 1) {
                    details.append(", ");

                }
            }
        }
        details.append("\n");

        // display selected sides
        details.append("Sides: ");

        if (sides.isEmpty()) {
            details.append("None");
        } else {
            for (int i = 0; i < sides.size(); i++) {
                details.append(sides.get(i));

                if (i < sides.size() - 1) {
                    details.append(", ");
                }
            }
        }
        details.append("\n");
        details.append("Price: $").append(getPrice());

        return details.toString();
    }
}
