package com.pluralsight.model;

import java.math.BigDecimal;

public class CraftingClass implements Component {
    public static final BigDecimal FULL_PRICE = new BigDecimal("50.00");
    public static final BigDecimal BUNDLE_PRICE = new BigDecimal("40.00");
    private final String craft;
    private boolean bundled;

    public CraftingClass(String craft, boolean bundled) {
        this.craft = craft;
        this.bundled = bundled;
    }

    public String getCraft() {
        return craft;
    }

    public boolean isBundled() {
        return bundled;
    }

    public void setBundled(boolean bundled) {
        this.bundled = bundled;
    }

    @Override
    public BigDecimal getPrice() {
        if (bundled) {
            return BUNDLE_PRICE;
        } else {
            return FULL_PRICE;
        }
    }

    @Override
    public String toString() {
        if (bundled) {
            return String.format("%s crafting class (kit discount)  -  $%.2f", craft, getPrice());
        } else {
            return String.format("%s crafting class  -  $%.2f", craft, getPrice());
        }
    }
}