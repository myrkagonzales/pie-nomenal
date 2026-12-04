package com.pluralsight.ui;

import com.pluralsight.models.*;
import com.pluralsight.util.ReceiptWriter;
import com.pluralsight.util.ConsoleStyles;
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
            System.out.println(ConsoleStyles.heading("WELCOME TO PIE-NOMENAL"));

            System.out.println(ConsoleStyles.highlight("1) \uD83C\uDF55 New Order"));
            System.out.println(ConsoleStyles.highlight("0)  \uD83D\uDEAA  Exit"));

            System.out.println(ConsoleStyles.GOLD + "\nChoose an option: " + ConsoleStyles.RESET);

            String choice = pizzaScanner.nextLine();

            switch (choice) {
                case "1":
                    startNewOrder();
                    break;
                case "0":
                    running = false;
                    System.out.println(ConsoleStyles.success("Thank you for visiting PIE-NOMENAL! ❤️"));
                    break;
                default:
                    System.out.println(ConsoleStyles.error("Invalid choice. Please try again."));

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
            System.out.println(ConsoleStyles.heading("YOUR ORDER"));
            System.out.println(ConsoleStyles.section("ORDER OPTIONS"));

            System.out.println("1) \uD83C\uDF55 Add Pizza");
            System.out.println("2) \uD83E\uDD64 Add Drink");
            System.out.println("3) \uD83C\uDF77 Add Wine");
            System.out.println("4) \uD83E\uDD56 Add Garlic Knots");
            System.out.println("5) \uD83E\uDDFE Checkout");
            System.out.println("6) ❌ Cancel Order");

            System.out.println(ConsoleStyles.GOLD
                    + "\nChoose an option: " + ConsoleStyles.RESET);

            String choice = pizzaScanner.nextLine();

            switch (choice) {
                case "1":
                    addPizza(order);
                    break;
                case "2":
                    addDrink(order);
                    break;
                case "3":
                    addWine(order);
                    break;
                case "4":
                    order.addItem(new GarlicKnots());
                    System.out.println(ConsoleStyles.success("Garlic knots added to your order! \uD83E\uDD56"));
                    break;
                case "5":
                    ordering = !checkout(order);
                    break;
                case "6":
                    order.cancel();
                    System.out.println(ConsoleStyles.error("Order cancelled."));
                    ordering = false;
                    break;
            }
        }
    }

    // ==================================================
    //                    DRINK MENU
    // ==================================================

    // allows the customer to choose a drink size and flavor
    // creates the drink and adds to current order
    private void addDrink(Order order) {

        // display the branded drink menu display
        System.out.println(ConsoleStyles.heading("REFRESH YOURSELF"));

        // ==================================================
        //                   CHOOSE DRINK SIZE
        // ==================================================

        // available drink sizes
        String[] sizes = {DrinkSize.SMALL, DrinkSize.MEDIUM, DrinkSize.LARGE};

        System.out.println(ConsoleStyles.section("CHOOSE YOUR SIZE"));

        // Display each size in numbered option
        for (int i = 0; i < sizes.length; i++) {
            System.out.println((i + 1) + ") \uD83E\uDD64 " + sizes[i]);
        }
        // read and validate the selected option
        // subtract 1 and array positions start at 0
        int sizeChoice = readChoice(sizes.length, false);
        String size = sizes[sizeChoice - 1];

        // ==================================================
        //                  CHOOSE DRINK FLAVOR
        // ==================================================

        // display available drink flavors
        String[] flavors = {
                "Cola",
                "Diet Cola",
                "Sprite",
                "Fruit Punch",
                "Water"
        };
        System.out.println(ConsoleStyles.section("CHOOSE YOUR FLAVOR"));
        for (int i = 0; i < flavors.length; i++) {
            System.out.println((i + 1) + ") \uD83E\uDD64 " + flavors[i]);
        }
        // Read the selected flavor and retrieve it from array
        int flavorChoice = readChoice(flavors.length, false);
        String flavor = flavors[flavorChoice - 1];

        // ==================================================
        //                  ADD DRINK TO ORDER
        // ==================================================

        // create the drink and add to order
        Drink drink = new Drink(size, flavor);
        order.addItem(drink);

        System.out.println(ConsoleStyles.success("Drink added to your order! \uD83E\uDD64 "));
        System.out.println(drink.displayDetails());

    }

    // ==================================================
    //                     WINE MENU
    // ==================================================

    // verifies age and ID eligibility before allowing wine orders
    private void addWine(Order order) {
        System.out.println(ConsoleStyles.heading("PIE-NOMINAL WINE SELECTION"));

        // ==================================================
        //                   AGE VERIFICATION
        // ==================================================

        // alcohol can only be ordered by customers who are 21 and older
        //ask the customer to confirm their age before showing wine options
        System.out.println(ConsoleStyles.error("21+ ONLY - ALCOHOL SERVICE RESTRICTED"));
        System.out.println("A valid government-issued photo ID is required.");

        System.out.println(ConsoleStyles.GOLD
                + "\nAre you at least 21 years old? (Y/N): "
                + ConsoleStyles.RESET);

        String ageChoice = pizzaScanner.nextLine();

        // if the customer is under 21 or does not confirm their age,
        //stop the wine ordering process and return to the order menu
        if (!ageChoice.equalsIgnoreCase("Y")) {
            System.out.println(ConsoleStyles.error("Wine cannot be ordered. You must be 21 or older."));
            return;
        }
        // ==================================================
        //                    ID CHECK
        // ==================================================

        //must also be able to present a valid gov. issued ID for staff to inspect
        System.out.print(ConsoleStyles.GOLD
                + "\nCan you present a valid government-issued photo ID "
                + "for staff to inspect? (Y/N): "
                + ConsoleStyles.RESET);
        String idChoice = pizzaScanner.nextLine();

        //do not allow order to continue if ID cannot be presented
        if (!idChoice.equalsIgnoreCase("Y")) {
            System.out.println(ConsoleStyles.error("Wine cannot be ordered without valid photo ID."));
            return;
        }
        System.out.println(ConsoleStyles.success(
                "ID presentation confirmed. Staff must inspect the ID "
                    + "before serving alcohol."));
        // ==================================================
        //                    WINE VARIETY
        // ==================================================

        // available wine selections
        String[] wineTypes = {WineType.RED, WineType.WHITE, WineType.ROSE};

        System.out.println(ConsoleStyles.section("CHOOSE YOUR WINE"));

        for (int i = 0; i < wineTypes.length; i++) {

            String wineLabel;
            if (WineType.RED.equals(wineTypes[i])) {
                wineLabel = "\uD83C\uDF77 Red Wine";
            } else if (WineType.WHITE.equals(wineTypes[i])) {
                wineLabel = "\uD83E\uDD42 White Wine";
            } else {
                wineLabel = "\uD83C\uDF38 Rose Wine";
            }

            System.out.println((i + 1) + ") " + wineLabel);
        }
        int typeChoice = readChoice(wineTypes.length, false);
        String type = wineTypes[typeChoice - 1];

        // ==================================================
        //                   SERVING OPTIONS
        // ==================================================

        // available serving options
        String[] servings = {WineServing.GLASS, WineServing.BOTTLE};

        System.out.println(ConsoleStyles.section("CHOOSE YOUR SERVING"));
        for (int i = 0; i < servings.length; i++) {

            String servingLabel;
            if (WineServing.GLASS.equals(servings[i])) {
                servingLabel = "\uD83C\uDF77 Glass";
            } else {
                servingLabel = "\uD83C\uDF7E Bottle";
            }

            System.out.println((i + 1) + ") " + servingLabel);
        }
        int servingChoice = readChoice(servings.length, false);
        String serving = servings[servingChoice - 1];

        // ==================================================
        //                  ADD WINE TO ORDER
        // ==================================================

        // create a wine object using customers choice and add to order
        Wine wine = new Wine(type,serving);
        order.addItem(wine);

        System.out.println(ConsoleStyles.success("Wine added to your order! \uD83C\uDF77"));
        System.out.println(wine.displayDetails());
    }

    // ==================================================
    //                 PIZZA CUSTOMIZATION
    // ==================================================

    // creates and customizes one pizza
    private void addPizza(Order order) {
        System.out.println(ConsoleStyles.heading("BUILD YOUR PIZZA"));
        System.out.println(ConsoleStyles.section("CHOOSE YOUR SIZE"));

        String[] sizes = {
                PizzaSize.PERSONAL,
                PizzaSize.MEDIUM,
                PizzaSize.LARGE
        };

        for (int i = 0; i < sizes.length; i++) {
            System.out.println((i + 1) + ") " + sizes[i]);
        }
        int sizeChoice = readChoice(sizes.length, false);
        String size = sizes[sizeChoice - 1];

        String[] crusts = {
                CrustType.THIN, CrustType.REGULAR,
                CrustType.THICK, CrustType.CAULIFLOWER
        };

        System.out.println(ConsoleStyles.section("CHOOSE YOUR CRUST"));
        for (int i = 0; i < crusts.length; i++) {
            System.out.println((i + 1) + ") " + crusts[i]);
        }

        int crustChoice = readChoice(crusts.length, false);
        String crust = crusts[crustChoice - 1];

        System.out.print(ConsoleStyles.GOLD
                + "\n\uD83E\uDDC0 Would you like stuffed crust? (Y/N): "
                + ConsoleStyles.RESET);
        boolean stuffedCrust = pizzaScanner.nextLine().equalsIgnoreCase("Y");

        Pizza pizza = new Pizza(size, crust, stuffedCrust);

        addToppings(pizza);
        // show personalized recommendations
        displayRecommendations(pizza);

        addSauces(pizza);
        addSides(pizza);

        System.out.println(ConsoleStyles.success("\nPizza added to your order! \uD83C\uDF55"));
        System.out.println(pizza.displayDetails());

        order.addItem(pizza);
    }

    // ==================================================
    //              SWARM RECOMMENDATIONS
    // ==================================================

    // display personalized topping recommendations for the customer
    private void displayRecommendations(Pizza pizza) {
        List<String> recommendations = swarmRecommendation.getRecommendations(pizza);

        System.out.println(ConsoleStyles.heading("SMART RECOMMENDATIONS"));
        if (recommendations.isEmpty()) {
            System.out.println("No recommendations available yet.");
            return;
        }
        System.out.println(ConsoleStyles.section("YOU MIGHT ALSO ENJOY"));

        for (String recommendation : recommendations) {
            System.out.println("✨ " + recommendation);
        }
        System.out.println(ConsoleStyles.success("Our recommendation... You choice! ❤️"));
    }

    // ==================================================
    //                   TOPPING MENU
    // ==================================================

    // allow the customer to select toppings
    private void addToppings(Pizza pizza) {
        boolean addingToppings = true;

        while (addingToppings) {
            System.out.println(ConsoleStyles.heading("CHOOSE YOUR TOPPINGS"));
            System.out.println(ConsoleStyles.section("TOPPING OPTIONS"));

            System.out.println("1) \uD83E\uDD6C Regular Toppings (Included)");
            System.out.println("2) \uD83E\uDD53 Premium Meats (Extra Charge)");
            System.out.println("3) \uD83E\uDDC0 Premium Cheese (Extra Charge)");

            System.out.println(ConsoleStyles.GOLD + "0) ✅ Finish Toppings"
                    + ConsoleStyles.RESET);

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
                            "Ham", "Chicken", "Meatball"
                    };
                    selectTopping(pizza, meats, ToppingCategory.PREMIUM, ToppingType.MEAT);
                    break;
                case 3:
                    String[] cheeses = {
                            "Mozzarella", "Parmesan", "Ricotta", "Goat Cheese",
                            "Feta", "Cheddar", "Provolone"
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
                               String category, String type) {

        System.out.println(ConsoleStyles.section("SELECT YOUR TOPPING"));

        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ") " + options[i]);
        }
        int choice = readChoice(options.length, false);
        System.out.print(ConsoleStyles.GOLD
                + "\nHow many portions of "
                + options[choice - 1]
                + " would you like? (1 = regular, 2 = extra): "
                + ConsoleStyles.RESET);

        int quantity = readPositiveNumber();

        Topping topping = new Topping(options[choice - 1], category, type, quantity);

        pizza.addTopping(topping);
        System.out.println(ConsoleStyles.success("Topping added! \uD83C\uDF55"));
    }

    // ==================================================
    //                     SAUCE MENU
    // ==================================================

    // allows the customer to select sauces
    private void addSauces(Pizza pizza) {
        String[] sauces = {
                Sauce.MARINARA, Sauce.ALFREDO, Sauce.PESTO,
                Sauce.BBQ, Sauce.BUFFALO, Sauce.OLIVE_OIL
        };
        boolean addingSauces = true;

        while (addingSauces) {
            System.out.println(ConsoleStyles.heading("CHOOSE YOUR SAUCES"));

            for (int i = 0; i < sauces.length; i++) {
                System.out.println((i + 1) + ")" + sauces[i]);
            }
            System.out.println(ConsoleStyles.GOLD + "0) ✅ Finish Sauces"
                    + ConsoleStyles.RESET);

            int choice = readChoice(sauces.length, true);
            if (choice == 0) {
                addingSauces = false;
            } else {
                pizza.addSauce(sauces[choice - 1]);
                System.out.println(ConsoleStyles.success("Sauce added! \uD83C\uDF45"));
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
            System.out.println(ConsoleStyles.heading("CHOOSE YOUR SIDES"));

            for (int i = 0; i < sides.length; i++) {
                System.out.println((i + 1) + ") " + sides[i]);
            }
            System.out.println(ConsoleStyles.GOLD + "0) ✅ Finish Sides"
                    + ConsoleStyles.RESET);

            int choice = readChoice(sides.length, true);

            if (choice == 0) {
                addingSides = false;
            } else {
                pizza.addSide(sides[choice - 1]);
                System.out.println(ConsoleStyles.success(sides[choice - 1] + " added! \uD83E\uDDC0"));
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
        System.out.println(ConsoleStyles.heading("ORDER CHECKOUT"));

        // ==================================================
        //                   ORDER SUMMARY
        // ==================================================
        // Display selected items, details and totals
        System.out.println(ConsoleStyles.section("YOUR ORDER SUMMARY"));
        System.out.println(order.displayDetails());

        // ==================================================
        //                  ORDER VALIDATION
        // ==================================================
        // Order must contain one valid purchase,
        // if not met, return to home menu

        if (!order.isValid()) {
            System.out.println(ConsoleStyles.error("This order is empty or does not meet requirements."));
            System.out.println(ConsoleStyles.highlight("Returning to the order menu."));
            return false;
        }

        // ==================================================
        //                CONFIRM OR CANCEL
        // ==================================================
        // ask for confirmation before generating a receipt
        System.out.println(ConsoleStyles.section("FINAL CONFIRMATION"));

        System.out.println(ConsoleStyles.GOLD
                + "\nWould you like to confirm your order? (Y/N):"
                + ConsoleStyles.RESET);

        String choice = pizzaScanner.nextLine();

        //If the customer confirms, generate and save receipt
        if (choice.equalsIgnoreCase("Y")) {
            System.out.println(ConsoleStyles.success("Order confirmed! Preparing your receipt... \uD83E\uDDFE"));

            createReceipt(order);
        } else {
            // if customer declines, order is cancel and discards items
            order.cancel();
            System.out.println(ConsoleStyles.error("Your order has been cancelled."));

            System.out.println(ConsoleStyles.highlight("Returning to the home screen."));
        }
        // check out complete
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
