package com.pluralsight.data;

import com.pluralsight.model.Component;
import com.pluralsight.model.Order;
import com.pluralsight.ui.View;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ReceiptWriter {
    public static void saveReceipt(Order order) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        String fileName = "receipt_" + LocalDateTime.now().format(formatter) + ".txt";
        Path folder = Path.of("receipts");
        Path file = folder.resolve(fileName);
        try (BufferedWriter bufferedWriter = Files.newBufferedWriter(file)) {
            bufferedWriter.write(LocalDateTime.now().format(formatter) + " " + formatReceipt(order) + "\n");
        } catch (IOException e) {
            View.displayMessageToUser("Error saving receipt file.");
        }
    }

    public static String formatReceipt(Order order) {
        String name = order.getCustomerName();
        List<Component> items = order.getItems();
        String price = order.getTotalPrice().toPlainString();
        List<String> itemStrings = new ArrayList<>();
        for (Component item : items) {
            itemStrings.add(item.toString());
        }
        return name + "\n" + formatStringListAsTable(itemStrings.stream().toList()) + "\n ~~ Order Total: $" + price;
    }

    public static String formatStringListAsTable(List<String> list) {
        String table = "";
        for (int i = 0; i < list.size(); i++) {
            table = table.concat("(" + (i + 1) + ") " + list.get(i) + "\n");
        }
        return table;
    }
}
