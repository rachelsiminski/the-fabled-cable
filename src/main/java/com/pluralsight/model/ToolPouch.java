package com.pluralsight.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ToolPouch {
    private static final BigDecimal PRICE = new BigDecimal("7.00");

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
        if (quantity < 1) {
            // TODO #2: error message
        } else {
            this.quantity = quantity;
        }
    }

    public BigDecimal getPrice() {
        return PRICE;
    }

//    public BigDecimal getTotal() {
//        return getPrice().multiply(new BigDecimal(getQuantity())).setScale(2, RoundingMode.HALF_UP);
//    }
}
