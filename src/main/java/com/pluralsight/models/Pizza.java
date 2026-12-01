package com.pluralsight.models;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// Representation of customers customized pizza order
public class Pizza extends Menu {

    // Storing pizza size, crust and stuffed crust selection
    private PizzaSize size;
    private CrustType crustType;
    private boolean stuffedCrust;

    // Stores the topping and sauce selected for this pizza order
    private List<Topping> toppings = new ArrayList<>();
    private List<Sauce> sauces = new ArrayList<>();

    // creates pizza with its selected size, crust, and stuffed crust option
    public Pizza(PizzaSize size, CrustType crustType, boolean stuffedCrust) {
        this.size = size;
        this.crustType = crustType;
        this.stuffedCrust = stuffedCrust;
    }

    public PizzaSize getSize() {
        return size;
    }

    public void setSize(PizzaSize size) {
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
    // returns the base price determined by pizza size
    public BigDecimal getBasedPrice() {
        return switch (size) {
            case PERSONAL -> new BigDecimal("8.50");
            case MEDIUM -> new BigDecimal("12.00");
            case LARGE -> new BigDecimal("16.50");
        };
        }

    // calculates the complete pizza price, including premium toppings
    @Override
    public BigDecimal getPrice() {
        // start with pizza base price
        BigDecimal total = getBasedPrice();

        // add the price of every topping
        for (Topping topping : toppings) {
            total = total.add(topping.getPrice(size));
        }
        // return the final pizza price
        return total;
    }
}
