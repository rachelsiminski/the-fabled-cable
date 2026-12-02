package com.pluralsight.model;

import java.math.BigDecimal;

public class Accessory extends Component {
    private static final BigDecimal SMALL_PRICE = new BigDecimal("1.00");
    private static final BigDecimal MEDIUM_PRICE = new BigDecimal("3.00");
    private static final BigDecimal LARGE_PRICE = new BigDecimal("5.00");
    private String accessoryName;
    private String accessorySize;

    public Accessory(String accessoryName) {
        this.accessoryName = accessoryName;
        this.accessorySize = calculateAccessorySize();
    }

    public String getAccessoryName() {
        return accessoryName;
    }

    public String getAccessorySize() {
        return accessorySize;
    }

    public void setAccessorySize(String accessorySize) {
        this.accessorySize = calculateAccessorySize();
    }

    private String calculateAccessorySize() {
        return switch (Kit.getKitSize()) {
            case "small" -> "small";
            case "medium" -> "medium";
            case "large" -> "large";
            default -> throw new IllegalStateException("Unexpected value: " + Kit.getKitSize());
        };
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
}