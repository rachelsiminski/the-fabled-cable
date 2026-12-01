package com.pluralsight.model;

import java.math.BigDecimal;

//TODO: I think my brain is too fried to figure this out today and its 3:50pm, so problem for tomorrow me
public class Accessory extends Component {
    private String accessoryName;
    private BigDecimal price;

    public Accessory(String accessoryName) {
        this.accessoryName = accessoryName;
        this.price = getPrice();
    }

    public String getAccessoryName() {
        return accessoryName;
    }

    @Override
    public BigDecimal getPrice() {
        return null;
        // TODO: I need the price to be based on the kit size
    }
}