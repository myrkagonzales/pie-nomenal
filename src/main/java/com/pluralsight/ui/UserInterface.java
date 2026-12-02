package com.pluralsight.ui;

import com.pluralsight.models.Order;
import com.pluralsight.models.Receipt;
import com.pluralsight.util.ReceiptWriter;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.io.IOException;
import java.util.Scanner;

// this class handles the screens and interaction with the customer
public class UserInterface {
    private final Scanner pizzaScanner = new Scanner(System.in);
    private final ReceiptWriter receiptWriter = new ReceiptWriter();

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
    private void startNewOrder() {
        Order order = new Order();

        System.out.println("\nNew order started.");
        System.out.println("Order customization will be added next.");

        checkout(order);
    }
    // displays order details and handles confirmation or cancellation
    private void checkout(Order order) {
        System.out.println("\n===== CHECKOUT =====");
        System.out.println(order.displayDetails());

        if (!order.isValid()) {
            System.out.println("This order is empty or does not meet requirements.");
            System.out.println("Returning to the home screen.");
            return;
        }
        System.out.println("Confirm order? (Y/N): ");
        String choice = pizzaScanner.nextLine();

        if (choice.equalsIgnoreCase("Y")) {
            creatReceipt(order);
        } else {
            order.cancel();
            System.out.println("Order cancelled.");
        }
    }
    // create and save customers receipt
    private void creatReceipt(Order order) {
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
