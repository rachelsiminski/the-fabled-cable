package com.pluralsight.model;

import com.pluralsight.ui.View;

import java.math.BigDecimal;
import java.util.List;

public class Pattern extends Component {
    private String patternName;
    private String patternSize;
    private BigDecimal price;

    public Pattern(String patternName, String patternSize) {
        this.patternName = patternName;
        this.patternSize = patternSize;
        this.price = getPrice();
    }

    public String getPatternName() {
        return patternName;
    }

    public String getPatternSize() {
        return patternSize;
    }

    @Override
    public BigDecimal getPrice() {
        return switch (patternSize.toLowerCase()) {
            case "small" -> new BigDecimal("2.00");
            case "medium" -> new BigDecimal("3.00");
            case "large" -> new BigDecimal("4.00");
            default -> BigDecimal.ZERO; // Error message??
        };
    }

    @Override
    public String toString() {
        return getPatternSize() + " " + getPatternName() + "  -  $" + getPrice();
    }
}
