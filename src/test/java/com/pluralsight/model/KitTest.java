package com.pluralsight.model;

import static org.junit.jupiter.api.Assertions.*;

class KitTest {

    @org.junit.jupiter.api.Test
    void addComponent() {
        Component fiberWash1 = new FiberWash(1, "small", "Yuzu and Pine", false);

        Kit newKit = new Kit ("small", "sweater", "wool", "black", "tweed", true);

        newKit.addAccessory(fiberWash1);
        //newKit.addComponent(newKit.getAccessoryList());
    }
}