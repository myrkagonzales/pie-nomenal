package com.pluralsight.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// this class represents a receipt for a customer's completed order
public class Receipt {

    // ==================================================
    //                       FIELDS
    // ==================================================

    // stores the customer's order
    private final Order order;

    // stores the date and time the receipt was created
    private final LocalDateTime createdAt;

    // ==================================================
    //                    CONSTRUCTOR
    // ==================================================

    // creates a receipt for an order and records its creation time
    public Receipt(Order order) {
        this.order = order;
        this.createdAt = LocalDateTime.now();

    }

    // ==================================================
    //                      GETTERS
    // ==================================================

    public Order getOrder() {
        return order;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // ==================================================
    //                  RECEIPT GENERATION
    // ==================================================

    // generate the text that will appear on the receipt
    public String generateText() {

        // formats the date and time for the receipt
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy hh:mm a");

        StringBuilder receiptText = new StringBuilder();

        receiptText.append("\n");
        receiptText.append("************************************************\n");
        receiptText.append("                 \uD83C\uDF55 PIE-NOMENAL \uD83C\uDF77\n");
        receiptText.append("************************************************\n");

        // ==================================================
        //                   ORDER DETAILS
        // ==================================================
        //display date and time associated with receipt
        receiptText.append("                 CUSTOMER RECEIPT\n");
        receiptText.append("------------------------------------------------\n");
        receiptText.append("Date: ")
                .append(createdAt.format(formatter))
                .append("\n");

        receiptText.append("------------------------------------------------\n");

        // combine and adds the order details and total to the receipt
        receiptText.append(order.displayDetails());

        // ==================================================
        //                  RECEIPT FOOTER
        // ==================================================

        receiptText.append("\n");
        receiptText.append("************************************************\n");
        receiptText.append("       THANK YOU FOR DINING WITH US!\n");
        receiptText.append("        WE HOPE TO SEE YOU AGAIN!\n");
        receiptText.append("************************************************\n");
        receiptText.append("              \uD83C\uDF55 PIE-NOMENAL \uD83C\uDF77\n");
        receiptText.append("\n");

        return receiptText.toString();
    }
}
