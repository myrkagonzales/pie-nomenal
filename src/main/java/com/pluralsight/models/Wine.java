package com.pluralsight.models;

// ==================================================
//                    WINE MODEL
// ==================================================


import java.math.BigDecimal;

public class Wine extends Menu {

    // ==================================================
    //                       FIELDS
    // ==================================================

    private WineType type;
    private WineServing serving;

    // ==================================================
    //                     CONSTRUCTOR
    // ==================================================

    public Wine(WineType type, WineServing serving) {
        this.type = type;
        this.serving = serving;
    }
    // ==================================================
    //                  GETTERS AND SETTERS
    // ==================================================

    public WineType getType() {
        return type;
    }

    public void setType(WineType type) {
        this.type = type;
    }

    public WineServing getServing() {
        return serving;
    }

    public void setServing(WineServing serving) {
        this.serving = serving;
    }

    // ==================================================
    //                   PRICING METHODS
    // ==================================================

    @Override
    public BigDecimal getPrice() {
        return switch (type) {
            case RED, WHITE -> switch (serving) {
                case GLASS -> new BigDecimal("8.00");
                case BOTTLE -> new BigDecimal("28.00");
            };
            case ROSE -> switch (serving) {
                case GLASS -> new BigDecimal("9.00");
                case BOTTLE -> new BigDecimal("30.00");
            };
        };
    }
        // ==================================================
        //                   DISPLAY METHODS
        // ==================================================
        public String displayDetails() {
            String wineName = switch (type) {
                case RED -> "Red Wine";
                case WHITE -> "White Wine";
                case ROSE -> "Rose Wine";
            };
            String servingName = switch (serving) {
                case GLASS -> "Glass";
                case BOTTLE -> "Bottle";
            };
            return String.format("%s (%s) - $%s",
                    wineName, servingName, getPrice());
        }
    }

