package com.pluralsight.ui;

import com.pluralsight.models.*;
import com.pluralsight.util.ReceiptWriter;
import com.pluralsight.util.SwarmRecommendation;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;


// Handles the screens and interaction with the customer
public class UserInterface {

    // ==================================================
    //                       FIELDS
    // ==================================================

    private final Scanner pizzaScanner = new Scanner(System.in);
    private final ReceiptWriter receiptWriter = new ReceiptWriter();
    // Handles personalized pizza recommendations
    private final SwarmRecommendation swarmRecommendation = new SwarmRecommendation();

    // ==================================================
    //                    MAIN MENU
    // ==================================================

    // display the main menu
    public void display() {
        boolean running = true;

        while (running) {
            System.out.println("\n===== PIE-NOMENAL =====");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.println("Choose an option: ");

            String choice = pizzaScanner.nextLine();
            switch (choice) {
                case "1":
                    startNewOrder();
                    break;
                case "0":
                    running = false;
                    System.out.println("Thank you for visiting PIE-NOMENAL!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");

            }
        }
    }

    // ==================================================
    //                   ORDER MANAGEMENT
    // ==================================================

    //creates a new order and displays its menu
    private void startNewOrder() {
        Order order = new Order();
        boolean ordering = true;

        while (ordering) {
            System.out.println("\n===== ORDER MENU =====");
            System.out.println("1) Add Pizza");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Garlic Knots");
            System.out.println("4) Checkout");
            System.out.println("5) Cancel Order");
            System.out.println("Choose an option: ");

            String choice = pizzaScanner.nextLine();
            switch (choice) {
                case "1":
                    addPizza(order);
                    break;
                case "2":
                    addDrink(order);
                    break;
                case "3":
                    order.addItem(new GarlicKnots());
                    System.out.println("Garlic knots added!");
                    break;
                case "4":
                    ordering = !checkout(order);
                    break;
                case "5":
                    order.cancel();
                    System.out.println("Order cancelled.");
                    ordering = false;
                    break;
            }
        }
    }

    // ==================================================
    //                    DRINK MENU
    // ==================================================

    // allows the customer to choose a drink size and flavor
    private void addDrink(Order order) {
        System.out.println("\n===== DRINK =====");

        // display available drink sizes
        DrinkSize[] sizes = DrinkSize.values();

        for (int i = 0; i < sizes.length; i++) {
            System.out.println((i + 1) + ")" + sizes[i]);
        }
        int sizeChoice = readChoice(sizes.length, false);
        DrinkSize size = sizes[sizeChoice - 1];

        // display available drink flavors
        String[] flavors = {
                "Cola",
                "Diet Cola",
                "Sprite",
                "Fruit Punch",
                "Water"
        };
        System.out.println("\nChoose your beverage: ");
        for (int i = 0; i < flavors.length; i++) {
            System.out.println((i + 1) + ") " + flavors[i]);
        }
        int flavorChoice = readChoice(flavors.length, false);
        String flavor = flavors[flavorChoice - 1];

        // create the drink and add to order
        Drink drink = new Drink(size, flavor);
        order.addItem(drink);

        System.out.println("\nDrink added to your order!");
        System.out.println(drink.displayDetails());

    }
    // ==================================================
    //                 PIZZA CUSTOMIZATION
    // ==================================================

    // creates and customizes one pizza
    private void addPizza(Order order) {
        System.out.println("\n===== PIZZA CUSTOMIZATION =====");

        PizzaSize[] sizes = PizzaSize.values();

        for (int i = 0; i < sizes.length; i++) {
            System.out.println((i + 1) + ") " + sizes[i]);
        }
        int sizeChoice = readChoice(sizes.length, false);
        PizzaSize size = sizes[sizeChoice - 1];

        CrustType[] crusts = CrustType.values();

        System.out.println("\nChoose your crust:");
        for (int i = 0; i < crusts.length; i++) {
            System.out.println((i + 1) + ") " + crusts[i]);
        }

        int crustChoice = readChoice(crusts.length, false);
        CrustType crust = crusts[crustChoice - 1];

        System.out.print("Would you like stuffed crust? (Y/N): ");
        boolean stuffedCrust = pizzaScanner.nextLine().equalsIgnoreCase("Y");

        Pizza pizza = new Pizza(size, crust, stuffedCrust);

        addToppings(pizza);
        // show personalized recommendations
        displayRecommendations(pizza);

        addSauces(pizza);
        addSides(pizza);

        System.out.println("\nPizza added to your order!");
        System.out.println(pizza.displayDetails());

        order.addItem(pizza);
    }

    // ==================================================
    //              SWARM RECOMMENDATIONS
    // ==================================================

    // display personalized topping recommendations for the customer
    private void displayRecommendations(Pizza pizza) {
        List<String> recommendations = swarmRecommendation.getRecommendations(pizza);

        System.out.println("\n===== PIE-NOMENAL SMART RECOMMENDATIONS =====");
        if (recommendations.isEmpty()) {
            System.out.println("No recommendations available yet.");
            return;
        }
        System.out.println("You might also enjoy:");

        for (String recommendation : recommendations) {
            System.out.println("- " + recommendation);
        }
        System.out.println("We recommend... You choose what to add!");
    }

    // ==================================================
    //                   TOPPING MENU
    // ==================================================

    // allow the customer to select toppings
    private void addToppings(Pizza pizza) {
        boolean addingToppings = true;

        while (addingToppings) {
            System.out.println("\n===== TOPPINGS =====");
            System.out.println("1) Regular Toppings");
            System.out.println("2) Premium Meats");
            System.out.println("3) Premium Cheese");
            System.out.println("0) Finish Toppings");

            int choice = readChoice(3, true);

            switch (choice) {
                case 1:
                    String[] regularToppings = {
                            "Onions", "Mushrooms", "Bell Peppers",
                            "Olives", "Tomatoes", "Spinach",
                            "Basil", "Pineapple", "Anchovies"
                    };
                    selectTopping(pizza, regularToppings, ToppingCategory.REGULAR, ToppingType.OTHER);
                    break;

                case 2:
                    String[] meats = {
                            "Pepperoni", "Sausage", "Bacon",
                            "Ham", "Chicken"
                    };
                    selectTopping(pizza, meats, ToppingCategory.PREMIUM, ToppingType.MEAT);
                    break;
                case 3:
                    String[] cheeses = {
                            "Mozzarella", "Cheddar", "Feta", "Provolone"
                    };
                    selectTopping(pizza, cheeses,
                            ToppingCategory.PREMIUM, ToppingType.CHEESE);
                    break;
                case 0:
                    addingToppings = false;
                    break;
            }

        }
    }

    // ==================================================
    //                 TOPPING SELECTION
    // ==================================================

    // add the selected topping and quantity to the pizza order
    private void selectTopping(Pizza pizza, String[] options,
                               ToppingCategory category, ToppingType type) {
        System.out.println("\nChoose a topping:");

        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ") " + options[i]);
        }
        int choice = readChoice(options.length, false);
        System.out.print("How many portions of "
                + options[choice - 1]
                + " would you like? (1 = regular, 2 = extra):");

        int quantity = readPositiveNumber();

        Topping topping = new Topping(options[choice - 1], category, type, quantity);

        pizza.addTopping(topping);
        System.out.println("Topping added!");
    }

    // ==================================================
    //                     SAUCE MENU
    // ==================================================

    // allows the customer to select sauces
    private void addSauces(Pizza pizza) {
        Sauce[] sauces = Sauce.values();
        boolean addingSauces = true;

        while (addingSauces) {
            System.out.println("\n===== SAUCES =====");

            for (int i = 0; i < sauces.length; i++) {
                System.out.println((i + 1) + ")" + sauces[i]);
            }
            System.out.println("0) Finish Sauces");

            int choice = readChoice(sauces.length, true);
            if (choice == 0) {
                addingSauces = false;
            } else {
                pizza.addSauce(sauces[choice - 1]);
                System.out.println("Sauce added!");
            }
        }
    }

    // ==================================================
    //                      SIDES MENU
    // ==================================================

    // allows the customer to select sides
    private void addSides(Pizza pizza) {
        String[] sides = {"Red Pepper", "Parmesan"};
        boolean addingSides = true;

        while (addingSides) {
            System.out.println("\n===== SIDES =====");

            for (int i = 0; i < sides.length; i++) {
                System.out.println((i + 1) + ") " + sides[i]);
            }
            System.out.println("0) Finish Sides");

            int choice = readChoice(sides.length, true);

            if (choice == 0) {
                addingSides = false;
            } else {
                pizza.addSide(sides[choice - 1]);
                System.out.println(sides[choice - 1] + " added!");
            }
        }

    }

    // ==================================================
    //                   INPUT VALIDATION
    // ==================================================

    // reads a menu choice and checks that it is within range
    private int readChoice(int maximum, boolean allowZero) {
        while (true) {
            System.out.print("Enter the choice: ");

            try {
                int choice = Integer.parseInt(pizzaScanner.nextLine());

                int minimum = allowZero ? 0 : 1;

                if (choice >= minimum && choice <= maximum) {
                    return choice;
                }
            } catch (NumberFormatException e) {
                // Invalid choice, requests for customer to try again
            }
            System.out.println("Invalid choice. Please try again.");
        }
    }

    // reads a positive number for topping quantity
    private int readPositiveNumber() {
        while (true) {
            System.out.print("Enter quantity: ");
            try {
                int quantity = Integer.parseInt(pizzaScanner.nextLine());
                if (quantity >= 1) {
                    return quantity;
                }
            } catch (NumberFormatException e) {
                // Ask again if the input is not a number
            }
            System.out.println("Please enter a number greater than zero.");
        }
    }

    // ==================================================
    //                  CHECKOUT PROCESS
    // ==================================================

    // displays order details and handles confirmation or cancellation
    private boolean checkout(Order order) {
        System.out.println("\n===== CHECKOUT =====");
        System.out.println(order.displayDetails());

        if (!order.isValid()) {
            System.out.println("This order is empty or does not meet requirements.");
            System.out.println("Returning to the order menu.");
            return false;
        }
        System.out.println("Confirm order? (Y/N): ");
        String choice = pizzaScanner.nextLine();

        if (choice.equalsIgnoreCase("Y")) {
            createReceipt(order);
        } else {
            order.cancel();
            System.out.println("Order cancelled.");
        }
        return true;
    }

    // ==================================================
    //                  RECEIPT GENERATION
    // ==================================================

    // create and save customers receipt
    private void createReceipt(Order order) {
        Receipt receipt = new Receipt(order);
        try {
            receiptWriter.saveReceipt(receipt);
            System.out.println("\nOrder confirmed!");
            System.out.println("Receipt saved successfully in the receipts folder.");
        } catch (IOException e) {
            System.out.println("There was a problem saving your receipt.");
            System.out.println("Error: " + e.getMessage());
        }
    }


}
