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

        InputCollector.pressEnterToContinue();
    }

    public BigDecimal getTotalPrice() {
        return calculatePrice();
    }

    private BigDecimal calculatePrice() {
        // TODO #5: calculatePrice should calculate the total value of the items in items list and return the sum
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (Object item : items) {
            // if (item instanceof List<?>) {
            // }
            if (item instanceof Component) {
                totalPrice = totalPrice.add(((Component) item).getPrice());
            }
            if (item instanceof Kit) {
                ((Kit) item).getPrice();
            }
        }
        return totalPrice;
    }

    public void addItem(Object item) {
        items.add(item);
    }

    public void addFiberWash() {
        String scent = Processor.processGetFiberWashScent();
        String fiberWashSize;
        boolean containsFiberWash = false;
        for (Object item : items) {
            if (item instanceof FiberWash) {
                containsFiberWash = true;
            }
            if (containsFiberWash) {
                fiberWashSize = Processor.processGetFiberWashSize();
            } else {
                fiberWashSize = kit.getKitSize();
            }
            FiberWash fiberWash = new FiberWash(fiberWashSize, scent);
            View.displayMessageToUser(fiberWash.getScent());
            View.displayMessageToUser(fiberWash.getFiberWashSize());
            addItem(fiberWash);
            View.displayMessageToUser("Fiber wash added to order!");
        }
    }

    public void addToolPouch() {
        boolean choice = Processor.processAddToolPouch();
        String craft;
        if (choice) {
            if (items.contains(kit)) {
                craft = kit.getCraft();
            } else {
                craft = Processor.processGetToolPouchCraft();
            }
            addItem(new ToolPouch(craft));
            View.displayMessageToUser("Tool pouch added to order!");
        }
    }

    public void checkout(Order order) {
        Processor.processCheckout(order);
    }
}
