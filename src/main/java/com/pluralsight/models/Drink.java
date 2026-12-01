package com.pluralsight.models;

import java.math.BigDecimal;

public class Drink extends Menu {

    // stores drinks size and flavor
    private DrinkSize size;
    private String flavor;

    // constructor that will create a drink with its selected size and flavor
    public Drink(DrinkSize size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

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
    // return the drink price
    @Override
    public BigDecimal getPrice() {
        return BigDecimal.ZERO;
    }
}
