package com.pluralsight.model;

import org.junit.jupiter.api.Test;

class OrderTest {

    @Test
    void addItem() {
        Order order = new Order("Rachel");
        order.addItem(new Kit());
        order.addItem(new FiberWash("small", "Yuzu and Pine"));
    }
}