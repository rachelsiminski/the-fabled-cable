package com.pluralsight.model;

import java.math.BigDecimal;

public abstract class Component {
    private int quantity;

    public Component (int quantity) {
        this.quantity = quantity;
    }

    public abstract BigDecimal getPrice();

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity < 1) {
            // TODO #2: Error message to handle invalid quantity
        } else {
            this.quantity = quantity;
        }
    }
}
