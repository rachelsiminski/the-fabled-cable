package com.pluralsight.model;

import com.pluralsight.ui.Processor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Kit implements Component {
    private static final BigDecimal SMALL_PRICE = new BigDecimal("10.00");
    private static final BigDecimal MEDIUM_PRICE = new BigDecimal("20.00");
    private static final BigDecimal LARGE_PRICE = new BigDecimal("35.00");
    private List<Component> accessoryList;
    private Accessory accessory;
    private String craft;
    private String kitSize;
    private String pattern;
    private String fiber;
    private String color;
    private String texture;
    private boolean isCaked;

    public Kit() {
        this.accessoryList = new ArrayList<>();
        this.kitSize = Processor.processKitSize();
        this.craft = Processor.processCraft();
        for (String accessoryName : Processor.processAccessories()) {
            accessoryList.add(new Accessory(accessoryName, calculateAccessorySize()));
        }
        this.pattern = Processor.processPattern();
        this.fiber = Processor.processFiber();
        this.color = Processor.processColor();
        this.texture = Processor.processTexture();
        this.isCaked = Processor.processIsCaked();
    }

    public List<Component> getAccessoryList() {
        return accessoryList;
    }

    public void setAccessoryList(List<Component> accessoryList) {
        this.accessoryList = accessoryList;
    }

    public String getCraft() {
        if (craft.equalsIgnoreCase("k")) {
            craft = "Knit";
        } else if (craft.equalsIgnoreCase("c")) {
            craft = "Crochet";
        }
        return craft;
    }

    public void setCraft(String craft) {
        this.craft = Processor.processCraft();
    }

    public Accessory getAccessory() {
        return accessory;
    }

    public void setAccessory(Accessory accessory) {
        this.accessory = new Accessory(Processor.processAccessory(), calculateAccessorySize());
        accessoryList.add(this.accessory);
    }

    public String getKitSize() {
        return kitSize;
    }

    public void setKitSize(String kitSize) {
        this.kitSize = Processor.processKitSize();
    }

    public String getPattern() {
        return pattern;
    }

    public void setPattern(String pattern) {
        this.pattern = Processor.processPattern();
    }

    public String getFiber() {
        return fiber;
    }

    public void setFiber(String fiber) {
        this.fiber = Processor.processFiber();
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = Processor.processColor();
    }

    public String getTexture() {
        return texture;
    }

    public void setTexture(String texture) {
        this.texture = Processor.processTexture();
    }

    public boolean isCaked() {
        return isCaked;
    }

    public void setCaked(boolean caked) {
        isCaked = Processor.processIsCaked();
    }

    @Override
    public BigDecimal getPrice() {
        return calculateKitPrice();
    }

    private BigDecimal calculateKitPrice() {
        BigDecimal kitPrice = switch (kitSize.toLowerCase()) {
            case "small" -> SMALL_PRICE;
            case "medium" -> MEDIUM_PRICE;
            case "large" -> LARGE_PRICE;
            default -> throw new IllegalStateException("Unexpected value: " + kitSize.toLowerCase());
        };
        return kitPrice.add(calculateAccessoriesPrice());
    }

    private BigDecimal calculateAccessoriesPrice() {
        BigDecimal accessoriesPrice = BigDecimal.ZERO;
        for (Component accessory : getAccessoryList()) {
            accessoriesPrice = accessoriesPrice.add(accessory.getPrice());
        }
        return accessoriesPrice;
    }

    private String calculateAccessorySize() {
        return switch (getKitSize().toLowerCase()) {
            case "small" -> "Small";
            case "medium" -> "Medium";
            case "large" -> "Large";
            default -> throw new IllegalStateException("Unexpected value: " + getKitSize());
        };
    }

    public void addAccessory(Component object) {
        accessoryList.add(object);
    }

    private String formatAccessories() {
        if (accessoryList.isEmpty()) {
            return "None";
        } else {
            List<String> accessoryNames = new ArrayList<>();
            for (Component accessory : accessoryList) {
                accessoryNames.add(accessory.toString());
            }
            return String.join("\n               ", accessoryNames);
        }
    }

    @Override
    public String toString() {
        return String.join(System.lineSeparator(),
                "Kit",
                String.format("    %-10s %s", "Craft:", craft),
                String.format("    %-10s %s", "Accessory:", formatAccessories()),
                String.format("    %-10s %s", "Size:", kitSize),
                String.format("    %-10s %s", "Pattern:", pattern),
                String.format("    %-10s %s", "Fiber:", fiber),
                String.format("    %-10s %s", "Color:", color),
                String.format("    %-10s %s", "Texture:", texture),
                String.format("    %-10s %s", "Caked:", isCaked ? "Yes" : "No"),
                String.format("    %-10s $%.2f", "Price:", getPrice()));
    }
}