package com.pluralsight.model;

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

    public void createKit(String kitSize, String pattern, String fiber, String color, String texture, boolean isCaked) {
        this.kit = new Kit(kitSize, pattern, fiber, color, texture, isCaked);
    }

    public BigDecimal getTotalPrice() {
        return calculatePrice();
    }

    private BigDecimal calculatePrice() {
        // TODO #5: calculatePrice should calculate the total value of the items in items list and return the sum
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (Object item : items) {
            if (item instanceof Component) {
                totalPrice = totalPrice.add(((Component) item).getPrice());
            }
            if (item instanceof List<?>) {
//                for (Component component : getKit().getComponentsList()) {
//                    totalPrice = totalPrice.add(component.getPrice());
//                }
            }
        }
        return totalPrice;
    }

    public void addItem(Object item) {
        items.add(item);
    }

}
