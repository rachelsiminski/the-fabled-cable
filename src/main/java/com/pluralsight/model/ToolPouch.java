package com.pluralsight.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ToolPouch extends Component {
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
}
