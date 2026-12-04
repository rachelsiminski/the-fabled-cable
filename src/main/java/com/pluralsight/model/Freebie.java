package com.pluralsight.model;

import java.math.BigDecimal;

public class Freebie implements Component {
    private final String freebieName;

    public Freebie(String name) {
        this.freebieName = name;
    }

    public String getFreebieName() {
        return freebieName;
    }

    @Override
    public BigDecimal getPrice() {
        return BigDecimal.ZERO;
    }

    @Override
    public String toString() {
        return freebieName + "  -  FREE";
    }
}
