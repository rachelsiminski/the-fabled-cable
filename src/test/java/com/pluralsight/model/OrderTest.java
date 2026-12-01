package com.pluralsight.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void addItem() {
        Order order = new Order("Rachel");
        order.addItem(new Kit("small", "", "", "", "", false));
        order.addItem(new FiberWash("small", "Yuzu and Pine", false));
    }
}