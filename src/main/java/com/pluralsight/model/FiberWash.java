package com.pluralsight.model;

import java.math.BigDecimal;

public class FiberWash implements Component {
    private static final BigDecimal SMALL_PRICE = new BigDecimal("5.00");
    private static final BigDecimal MEDIUM_PRICE = new BigDecimal("8.00");
    private static final BigDecimal LARGE_PRICE = new BigDecimal("11.00");
    private String fiberWashSize;
    private String scent;

    public FiberWash(String fiberWashSize, String scent) {
        this.fiberWashSize = fiberWashSize;
        this.scent = scent;
    }

    public String getScent() {
        return scent;
    }

    public void setScent(String scent) {
        this.scent = scent;
    }

    public String getFiberWashSize() {
        return fiberWashSize;
    }

    public void setFiberWashSize(String fiberWashSize) {
        this.fiberWashSize = fiberWashSize;
    }

    @Override
    public BigDecimal getPrice() {
        return calculatePrice();
    }

    private BigDecimal calculatePrice() {
        if (getFiberWashSize().equalsIgnoreCase("small")) {
            return SMALL_PRICE;
        } else if (getFiberWashSize().equalsIgnoreCase("medium")) {
            return MEDIUM_PRICE;
        } else if (getFiberWashSize().equalsIgnoreCase("large")) {
            return LARGE_PRICE;
        } else {
            return BigDecimal.ZERO;
        }
    }

    @Override
    public String toString() {
        return getFiberWashSize() + " " + getScent() + " fiber wash  -  $" + getPrice();
    }
}
