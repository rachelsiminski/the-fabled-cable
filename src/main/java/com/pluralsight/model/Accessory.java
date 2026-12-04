package com.pluralsight.model;

import java.math.BigDecimal;

public class Accessory implements Component {
    private static final BigDecimal SMALL_PRICE = new BigDecimal("1.00");
    private static final BigDecimal MEDIUM_PRICE = new BigDecimal("3.00");
    private static final BigDecimal LARGE_PRICE = new BigDecimal("5.00");
    private final String accessoryName;
    private String accessorySize;

    public Accessory(String accessoryName, String accessorySize) {
        this.accessoryName = accessoryName;
        this.accessorySize = accessorySize;
    }

    public String getAccessoryName() {
        return accessoryName;
    }

    public String getAccessorySize() {
        return accessorySize;
    }

    public void setAccessorySize(String accessorySize) {
        this.accessorySize = accessorySize;
    }

    @Override
    public BigDecimal getPrice() {
        if (getAccessorySize().equalsIgnoreCase("small")) {
            return SMALL_PRICE;
        } else if (getAccessorySize().equalsIgnoreCase("medium")) {
            return MEDIUM_PRICE;
        } else if (getAccessorySize().equalsIgnoreCase("large")) {
            return LARGE_PRICE;
        } else {
            return BigDecimal.ZERO;
        }
    }

    @Override
    public String toString() {
        return getAccessorySize() + " " + getAccessoryName() + "  -  $" + getPrice();
    }
}