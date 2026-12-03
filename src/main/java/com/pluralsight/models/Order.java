package com.pluralsight.models;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


// this class represents a customers order at the store
public class Order {

    // ==================================================
    //                       FIELDS
    // ==================================================

    // store all menu items to the customers order
    private final List<Menu> items = new ArrayList<>();

    // ==================================================
    //                ORDER MANAGEMENT
    // ==================================================

    // adds a menu item to the order
    public void addItem(Menu menu) {
        items.add(menu);
    }

    // returns all items currently in the order
    public List<Menu> getItems() {
        return items;
    }

    // removes all items when a customer cancels an order
    public void cancel() {
        items.clear();
    }

    // ==================================================
    //                  PRICING METHODS
    // ==================================================

    // calculates the total price of all items in the order
    public BigDecimal calculateTotal() {
        BigDecimal total = BigDecimal.ZERO;

        for (Menu menu : items) {
            total = total.add(menu.getPrice());
        }
        return total;
    }

    // ==================================================
    //                 ORDER VALIDATION
    // ==================================================

    //check whether the order meets the stores requirements
    // an order must contain at least one pizza
    // or garlic knots or a drink if no pizza is ordered
    public boolean isValid() {
        boolean hasPizza = false;
        boolean hasDrink = false;
        boolean hasGarlicKnots = false;

        for (Menu menu : items) {
            if (menu instanceof Pizza) {
                hasPizza = true;
            } else if (menu instanceof Drink || menu instanceof Wine) {
                hasDrink = true;
            } else if (menu instanceof GarlicKnots) {
                hasGarlicKnots = true;
            }
        }
        return hasPizza || hasDrink || hasGarlicKnots;
    }

    // ==================================================
    //                  DISPLAY METHODS
    // ==================================================

    // displays the items and total price of the order
    public String displayDetails() {
        StringBuilder details = new StringBuilder();

        details.append("PIE-NOMENAL ORDER\n");
        details.append("--------------------------\n");

        /// display each item in the order
        for (Menu menu : items) {
            // if the item is a pizza, display its full customization details
            if (menu instanceof Pizza) {
                Pizza pizza = (Pizza) menu;
                details.append(pizza.displayDetails());
            } else if (menu instanceof Drink) {
                Drink drink = (Drink) menu;
                details.append(drink.displayDetails());
            } else if (menu instanceof Wine) {
                Wine wine = (Wine) menu;
                details.append("\uD83C\uDF77 ");
                details.append(wine.displayDetails());
        } else if (menu instanceof GarlicKnots) {
                    GarlicKnots garlicKnots = (GarlicKnots) menu;
                    details.append(garlicKnots.displayDetails());
                } else {
                    //display the name and price of other menu items
                    details.append(menu.getClass().getSimpleName());
                    details.append(" - $");
                    details.append(menu.getPrice());
                }
                details.append("\n--------------------------\n");
            }
            // display complete order total
            details.append("Total: $");
            details.append(calculateTotal());

            return details.toString();
        }
    }

