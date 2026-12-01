package com.pluralsight.models;

import java.math.BigDecimal;

// this class represents that garlic knots can be added to a customers order
public class GarlicKnots extends Menu {

    // creates a garlic knots menu item
    public GarlicKnots() {

    }
    // returns the price of garlic knots
    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("1.50");
    }
}
