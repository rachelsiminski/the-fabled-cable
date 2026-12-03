package com.pluralsight.model;

import com.pluralsight.ui.InputCollector;
import com.pluralsight.ui.Processor;
import com.pluralsight.ui.View;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Object> items;
    private Kit kit;
    private String customerName;
    private BigDecimal totalPrice;

    public Order(String customerName) {
        items = new ArrayList<>();
        this.customerName = customerName;
    }

    public List<Object> getItems() {
        return items;
    }

    public void setItems(List<Object> items) {
        this.items = items;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Kit getKit() {
        return kit;
    }

    public void buildKit() {
        kit = Processor.processBuildKit();
        addItem(kit);
    }

    public BigDecimal getTotalPrice() {
        return calculatePrice();
    }

    private BigDecimal calculatePrice() {
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (Object item : items) {
            if (item instanceof Component) {
                totalPrice = totalPrice.add(((Component) item).getPrice());
            }
            if (item instanceof Kit) {
                totalPrice = totalPrice.add(((Kit) item).getPrice());
            }
        }
        return totalPrice;
    }

    public void addItem(Object item) {
        items.add(item);
        View.displayMessageToUser("\n");
    }

    public void addFiberWash() {
        String scent = Processor.processGetFiberWashScent();
        String fiberWashSize = Processor.processGetFiberWashSize();
        FiberWash fiberWash = new FiberWash(fiberWashSize, scent);
        View.displayMessageToUser(fiberWash.toString());
        addItem(fiberWash);
        View.displayMessageToUser("Fiber wash added to order!");
        View.displayMessageToUser("\n");
        InputCollector.pressEnterToContinue();
    }

    public void addToolPouch() {
        String craft;
        if (items.contains(kit)) {
            craft = kit.getCraft();
        } else {
            craft = Processor.processGetToolPouchCraft();
            if (craft.equalsIgnoreCase("k")) {
                craft = "Knit";
            } else if (craft.equalsIgnoreCase("c")) {
                craft = "Crochet";
            }
        }
        ToolPouch toolPouch = new ToolPouch(craft);
        View.displayMessageToUser(toolPouch.toString());
        addItem(toolPouch);
        View.displayMessageToUser("Tool pouch added to order!");
        View.displayMessageToUser("\n");
        InputCollector.pressEnterToContinue();
    }

    public void addFreebies() {
        String choice = Processor.processFreebies();
        if (choice.equals("Both") || choice.equals("Care Card")) {
            addItem(new Freebie("Care Instructions Card"));
        }
        if (choice.equals("Both") || choice.equals("Fiber Wash")) {
            String scent = Processor.processGetFiberWashScent();
            addItem(new Freebie("Sample " + scent + " fiber wash"));
        }
    }

    public void checkout(Order order) {
        Processor.processCheckout(order);
        View.displayMessageToUser("\n");
        InputCollector.pressEnterToContinue();
    }
}
