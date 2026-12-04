package com.pluralsight.models;

// ==================================================
//                    WINE MODEL
// ==================================================


import java.math.BigDecimal;

public class Wine extends Menu {

    // ==================================================
    //                       FIELDS
    // ==================================================

    private String type;
    private String serving;

    // ==================================================
    //                     CONSTRUCTOR
    // ==================================================

    public Wine(String type, String serving) {
        this.type = type;
        this.serving = serving;
    }
    // ==================================================
    //                  GETTERS AND SETTERS
    // ==================================================

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getServing() {
        return serving;
    }

    public void setServing(String serving) {
        this.serving = serving;
    }

    // ==================================================
    //                   PRICING METHODS
    // ==================================================

    @Override
    public BigDecimal getPrice() {
        if (WineType.RED.equals(type) || WineType.WHITE.equals(type)) {
            if (WineServing.GLASS.equals(serving)) {
                return new BigDecimal("8.00");
            } else if (WineServing.BOTTLE.equals(serving)) {
                return new BigDecimal("28.00");
            }
        } else if (WineType.ROSE.equals(type)) {
            if (WineServing.GLASS.equals(serving)) {
                return new BigDecimal("9.00");
            } else if (WineServing.BOTTLE.equals(serving)) {
                return new BigDecimal("30.00");
            }
        }
        throw new IllegalArgumentException("Invalid wine selection");
    }
        // ==================================================
        //                   DISPLAY METHODS
        // ==================================================
        public String displayDetails() {
            String wineName;
            if (WineType.RED.equals(type)) {
                wineName = "Red Wine";
            } else if (WineType.WHITE.equals(type)) {
                wineName = "White Wine";
            } else {
                wineName = "Rose Wine";
            }
            String servingName;
            if (WineServing.GLASS.equals(serving)) {
                servingName = "Glass";
            } else {
                servingName = "Bottle";
            }
            return String.format("%s (%s) - $%s",
                    wineName, servingName, getPrice());
        }
    }

