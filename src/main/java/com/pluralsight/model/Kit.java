package com.pluralsight.model;

import com.pluralsight.ui.Processor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Kit {
    private List<Object> componentsList;
    private List<Component> accessoryList;
    private Accessory accessory;
    private String craft;
    private String kitSize;
    private String pattern;
    private String fiber;
    private String color;
    private String texture;
    private BigDecimal price;
    private boolean isCaked;

    public Kit() {
        this.componentsList = new ArrayList<>();
        this.accessoryList = new ArrayList<>();
        this.kitSize = Processor.processKitSize();
        this.craft = Processor.processCraft();
        this.accessory = new Accessory(Processor.processAccessory(), calculateAccessorySize());
        this.pattern = Processor.processPattern();
        this.fiber = Processor.processFiber();
        this.color = Processor.processColor();
        this.texture = Processor.processTexture();
        this.isCaked = Processor.processIsCaked();
    }

    public List<Object> getComponentsList() {
        return componentsList;
    }

    public void setComponentsList(List<Object> componentsList) {
        this.componentsList = componentsList;
    }

    public List<Component> getAccessoryList() {
        return accessoryList;
    }

    public void setAccessoryList(List<Component> accessoryList) {
        this.accessoryList = accessoryList;
    }

    public String getCraft() {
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

    public BigDecimal getPrice() {
        return calculateKitPrice();
    }

    private BigDecimal calculateKitPrice() {
        return calculateComponentsPrice().add(calculateAccessoriesPrice());
    }

    private BigDecimal calculateComponentsPrice() {
        BigDecimal componentsPrice = BigDecimal.ZERO;
        for (Object component : getComponentsList()) {
            if (component instanceof Component) {
                componentsPrice = componentsPrice.add(((Component) component).getPrice());
            }
            if (component instanceof List<?>) {
                componentsPrice = componentsPrice.add(calculateAccessoriesPrice());
            }
        }
        return componentsPrice;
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
            case "small" -> "small";
            case "medium" -> "medium";
            case "large" -> "large";
            default -> throw new IllegalStateException("Unexpected value: " + getKitSize());
        };
    }

    public void addComponent(Object object) {
        componentsList.add(object);
    }

    public void addAccessory(Component object) {
        accessoryList.add(object);
    }

    @Override
    public String toString() {
        return String.join(System.lineSeparator(),
                "Kit",
                String.format("    %-10s %s", "Craft:", craft),
                String.format("    %-10s %s", "Accessory:", accessory),
                String.format("    %-10s %s", "Size:", kitSize),
                String.format("    %-10s %s", "Pattern:", pattern),
                String.format("    %-10s %s", "Fiber:", fiber),
                String.format("    %-10s %s", "Color:", color),
                String.format("    %-10s %s", "Texture:", texture),
                String.format("    %-10s %s", "Caked:", isCaked ? "Yes" : "No"),
                String.format("    %-10s $%.2f", "Price:", getPrice()));
    }
}