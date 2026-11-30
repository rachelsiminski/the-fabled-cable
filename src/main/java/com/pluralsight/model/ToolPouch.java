package com.pluralsight.model;

import java.math.BigDecimal;

public class ToolPouch {
    private final BigDecimal PRICE = new BigDecimal("7.00");

    private String craft;
    private int quantity;

    public ToolPouch(String craft, int quantity) {
        this.craft = craft;
        this.quantity = quantity;
    }

    public String getCraft() {
        return craft;
    }

    public void setCraft(String craft) {
        this.craft = craft;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return PRICE;
    }
}
