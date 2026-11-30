package com.pluralsight.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class FiberWash {
    private String fiberWashSize;
    private String scent;
    private BigDecimal price;
    private int amount;
    private boolean isSample;
    public static final List<String> SCENTS = List.of("Yuzu and Pine", "Peppermint", "Teakwood", "Lavender", "Eucalyptus", "Unscented");

    public FiberWash(String fiberWashSize, String scent, BigDecimal price, int amount, boolean isSample) {
        this.fiberWashSize = fiberWashSize;
        this.scent = scent;
        this.price = price;
        this.amount = amount;
        this.isSample = isSample;
    }

    public boolean isSample() {
        return isSample;
    }

    public void setSample(boolean sample) {
        isSample = sample;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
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
}
