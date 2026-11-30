package com.pluralsight.model;

import java.math.BigDecimal;
import java.util.List;

public class Order {
    private List<Object> items;
    private String customerName;
    private BigDecimal totalPrice;

    public Order(String customerName) {
        //this.items = items;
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

    public BigDecimal getTotalPrice() {
        // TODO #4: getTotalPrice should return calculatePrice()
        return totalPrice;
    }

    private BigDecimal calculatePrice() {
        // TODO #5: calculatePrice should calculate the total value of the items in items list and return the sum
        return null;
    }

    public void addItem(Object item) {
        items.add(item);
    }

}
