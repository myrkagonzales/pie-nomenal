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
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        StringBuilder receiptText = new StringBuilder();

        receiptText.append("================================\n");
        receiptText.append("           PIE-NOMENAL\n");
        receiptText.append("================================\n");
        receiptText.append("Date: ");
        receiptText.append(createdAt.format(formatter));
        receiptText.append("\n\n");

        // combine and adds the order details and total to the receipt
        receiptText.append(order.displayDetails());

        receiptText.append("\n================================\n");
        receiptText.append("       THANK YOU!\n");
        receiptText.append("================================\n");

        return receiptText.toString();
    }
}
