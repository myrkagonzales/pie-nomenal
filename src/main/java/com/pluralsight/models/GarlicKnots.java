package com.pluralsight.models;

import java.math.BigDecimal;

// this class represents that garlic knots can be added to a customers order
public class GarlicKnots extends Menu {

    // ==================================================
    //                    CONSTRUCTOR
    // ==================================================

    // creates a garlic knots menu item
    public GarlicKnots() {

    }

    // ==================================================
    //                   PRICING METHODS
    // ==================================================

    // returns the price of garlic knots
    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("1.50");
    }

    // ==================================================
    //                   DISPLAY METHODS
    // ==================================================

    // creates a readable description of the garlic knots
    public String displayDetails() {
        StringBuilder details = new StringBuilder();

        details.append("Garlic Knots\n");
        details.append("Price: $").append(getPrice());

        return details.toString();
    }
}
