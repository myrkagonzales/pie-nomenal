package com.pluralsight.util;
import com.pluralsight.models.Receipt;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.format.DateTimeFormatter;


// ReceiptWriter handles saving customers receipt to text files
public class ReceiptWriter {

    // ==================================================
    //                  RECEIPT SAVING
    // ==================================================

    // saves a receipt inside the receipts folder
    public void saveReceipt(Receipt receipt) throws IOException {

        //Formats the receipt filename using the required date and time
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        // creates the filename using the receipt creation date and time
        String fileName = receipt.getCreatedAt().format(formatter) + ".txt";

        //creates the receipt folder if it does not already exist
        Path receiptFolder = Path.of("receipts");
        Files.createDirectories(receiptFolder);

        //Creates the complete path for the receipt file
        Path receiptFile = receiptFolder.resolve(fileName);

        // Writes the receipt text into the file
        try (BufferedWriter writer = Files.newBufferedWriter(receiptFile)) {
            writer.write(receipt.generateText());

        }
    }


}
