package com.pluralsight.model;

import java.math.BigDecimal;

public class ToolPouch implements Component {
    private static final BigDecimal PRICE = new BigDecimal("7.00");
    private String craft;

    public ToolPouch(String craft) {
        this.craft = craft;
    }

    public String getCraft() {
        return craft;
    }

    public void setCraft(String craft) {
        this.craft = craft;
    }

    @Override
    public BigDecimal getPrice() {
        return PRICE;
    }

    @Override
    public String toString() {
        return getCraft() + " pouch  -  $" + getPrice();
    }
}
