package com.pluralsight.models;

import java.math.BigDecimal;

// this class represents a drink added to a customers order
public class Drink extends Menu {

    // ==================================================
    //                       FIELDS
    // ==================================================

    // stores drinks size and flavor
    private DrinkSize size;
    private String flavor;

    // ==================================================
    //                    CONSTRUCTOR
    // ==================================================

    // constructor that will create a drink with its selected size and flavor
    public Drink(DrinkSize size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    // ==================================================
    //                GETTERS AND SETTERS
    // ==================================================

    public DrinkSize getSize() {
        return size;
    }

    public void setSize(DrinkSize size) {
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
        return switch (size) {
            case SMALL -> new BigDecimal("2.00");
            case MEDIUM -> new BigDecimal("2.50");
            case LARGE -> new BigDecimal("3.00");
        };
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
