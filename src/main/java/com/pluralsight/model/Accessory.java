package com.pluralsight.model;

import java.math.BigDecimal;
import java.util.List;

//TODO: I think my brain is too fried to figure this out today and its 3:50pm, so problem for tomorrow me
public class Accessory extends Component {
    private static final List<String> ACCESSORY_NAME_LIST = List.of("Knitting needles", "Crochet hook",
            "Stitch markers", "Measuring tape", "Needle caps", "Buttons");
    private String accessoryName;
    private BigDecimal price;

    public Accessory(String accessoryName) {
        this.accessoryName = accessoryName;
    }

    @Override
    public BigDecimal getPrice() {
        return null;
    }
}
