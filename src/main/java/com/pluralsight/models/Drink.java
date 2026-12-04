package com.pluralsight.models;

import java.math.BigDecimal;

// this class represents a drink added to a customers order
public class Drink extends Menu {

    // ==================================================
    //                       FIELDS
    // ==================================================

    // stores drinks size and flavor
    private String size;
    private String flavor;

    // ==================================================
    //                    CONSTRUCTOR
    // ==================================================

    // constructor that will create a drink with its selected size and flavor
    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    // ==================================================
    //                GETTERS AND SETTERS
    // ==================================================

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    // ==================================================
    //                   PRICING METHODS
    // ==================================================

    // returns the drink price on its size
    @Override
    public BigDecimal getPrice() {
        if (DrinkSize.SMALL.equals(size)) {
            return new BigDecimal("2.00");
        } else if (DrinkSize.MEDIUM.equals(size)) {
            return new BigDecimal("2.50");
        } else if (DrinkSize.LARGE.equals(size)) {
            return new BigDecimal("3.00");
        } else {
            throw new IllegalArgumentException("Invalid drink size");
        }
    }

    // ==================================================
    //                   DISPLAY METHODS
    // ==================================================

    // create a readable description of the customer's drink
    // to appear consistently in the summary and receipt
    public String displayDetails() {
        StringBuilder details = new StringBuilder();

        details.append("\uD83E\uDD64 ").append(flavor).append(" Drink\n");

        details.append("   Size: ").append(size).append("\n");

        details.append("   Price: $").append(getPrice());

        return details.toString();

    }
}
