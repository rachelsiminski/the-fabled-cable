package com.pluralsight.ui;

import com.pluralsight.data.ReceiptWriter;
import com.pluralsight.model.Component;
import com.pluralsight.model.Kit;
import com.pluralsight.model.Order;
import com.pluralsight.model.Pattern;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Processor {
    private static final List<Pattern> PATTERN_LIST = List.of(new Pattern("Hat", "Small"),
            new Pattern("Scarf", "Small"),
            new Pattern("Amigurumi", "Medium"),
            new Pattern("Rug", "Medium"),
            new Pattern("Blanket", "Large"),
            new Pattern("Sweater", "Large"));
    private static final List<String> COLOR_LIST = List.of("Black", "Gray", "Brown",
            "Red", "Orange", "Blue", "Green", "Pink", "Variegated");
    private static final List<String> TEXTURE_LIST = List.of("Tweed", "Heather",
            "Metallic Strand", "Roving", "Hand-Spun", "Sequin");
    private static final List<String> ACCESSORY_LIST = List.of("Knitting needles", "Crochet hook",
            "Stitch markers", "Measuring tape", "Needle caps", "Buttons");
    private static final List<String> SCENTS_LIST = List.of("Yuzu and Pine", "Peppermint",
            "Teakwood", "Lavender", "Eucalyptus", "Unscented");
    private static final List<String> FIBER_WASH_SIZE_LIST = List.of("Small", "Medium", "Large");
    private static final List<String> FIBER_TYPE_LIST = List.of("Wool", "Cotton", "Acrylic", "Polyester");
    private static final List<String> SIZE_LIST = List.of("Small", "Medium", "Large");

    public static List<String> formatPatternsList() {
        List<String> patternInfoList = new ArrayList<>();
        for (Pattern pattern : PATTERN_LIST) {
            patternInfoList.add("Name: " + pattern.getPatternName() +
                    ", Size: " + pattern.getPatternSize() + "\n");
        }
        return patternInfoList;
    }

    public static String processCraft() {
        View.displayMessageToUser("~~ Craft ~~");
        while (true) {
            String craft = InputCollector.promptForString("""
                    
                    (1) Knit
                    (2) Crochet
                    
                    - """);
            switch (craft.toLowerCase()) {
                case "1", "k", "knit" -> {
                    return "Knit";
                }
                case "2", "c", "crochet" -> {
                    return "Crochet";
                }
                default -> View.displayMessageToUser("Invalid selection, please enter a selection from the list.\n");
            }
        }
    }

    public static String processKitSize() {
        View.displayMessageToUser("~~ Size ~~");
        View.displayStringListAsTable(SIZE_LIST);
        while (true) {
            String size = InputCollector.promptForString("""
                    
                    ~ Which kit size would you like? ~
                    
                    - """);
            switch (size.toLowerCase()) {
                case "1", "s", "small" -> {
                    return "Small";
                }
                case "2", "m", "medium" -> {
                    return "Medium";
                }
                case "3", "l", "large" -> {
                    return "Large";
                }
                default -> View.displayMessageToUser("Invalid selection, please enter a selection from the list.\n");
            }
        }
    }

    public static String processPattern() {
        View.displayMessageToUser("~~ Patterns ~~");
        View.displayStringListAsTable(formatPatternsList());
        while (true) {
            String pattern = InputCollector.promptForString("""
                    
                    ~ Which pattern would you like? ~
                    
                    - """);
            switch (pattern.toLowerCase()) {
                case "1", "hat" -> {
                    return PATTERN_LIST.get(0).getPatternName();
                }
                case "2", "scarf" -> {
                    return PATTERN_LIST.get(1).getPatternName();
                }
                case "3", "amigurumi" -> {
                    return PATTERN_LIST.get(2).getPatternName();
                }
                case "4", "rug" -> {
                    return PATTERN_LIST.get(3).getPatternName();
                }
                case "5", "blanket" -> {
                    return PATTERN_LIST.get(4).getPatternName();
                }
                case "6", "sweater" -> {
                    return PATTERN_LIST.get(5).getPatternName();
                }
                default -> View.displayMessageToUser("Invalid selection, please enter a selection from the list.\n");
            }
        }
    }

    public static String processFiber() {
        View.displayMessageToUser("~~ Fiber ~~");
        View.displayStringListAsTable(FIBER_TYPE_LIST);
        while (true) {
            String fiberType = InputCollector.promptForString("""
                    
                    ~ Which fiber would you like? ~
                    
                    - """);
            switch (fiberType.toLowerCase()) {
                case "1", "wool" -> {
                    return "Wool";
                }
                case "2", "cotton" -> {
                    return "Cotton";
                }
                case "3", "acrylic" -> {
                    return "Acrylic";
                }
                case "4", "polyester" -> {
                    return "Polyester";
                }
                default -> View.displayMessageToUser("Invalid selection, please enter a selection from the list.\n");
            }
        }
    }

    public static boolean processIsCaked() {
        View.displayMessageToUser("""
                ~~ Cake ~~
                (1) Yes
                (2) No""");
        while (true) {
            String cake = InputCollector.promptForString("""
                    
                    ~ Would you like to have your yarn wound into a cake? ~
                    
                    - """);
            switch (cake.toLowerCase()) {
                case "1", "yes", "y" -> {
                    return true;
                }
                case "2", "no", "n" -> {
                    return false;
                }
                default -> View.displayMessageToUser("Invalid selection, please enter a selection from the list.\n");
            }
        }
    }

    public static String processColor() {
        View.displayMessageToUser("~~ Colors ~~");
        View.displayStringListAsTable(COLOR_LIST);
        while (true) {
            String color = InputCollector.promptForString("""
                    
                    ~ Which color would you like? ~
                    
                    - """);
            switch (color.toLowerCase()) {
                case "1", "black" -> {
                    return "Black";
                }
                case "2", "gray", "grey" -> {
                    return "Gray";
                }
                case "3", "brown" -> {
                    return "Brown";
                }
                case "4", "red" -> {
                    return "Red";
                }
                case "5", "orange" -> {
                    return "Orange";
                }
                case "6", "blue" -> {
                    return "Blue";
                }
                case "7", "green" -> {
                    return "Green";
                }
                case "8", "pink" -> {
                    return "Pink";
                }
                case "9", "variegated" -> {
                    return "Variegated";
                }
                default -> View.displayMessageToUser("Invalid selection, please enter a selection from the list.\n");
            }
        }
    }

    public static String processTexture() {
        View.displayMessageToUser("~~ Textures ~~");
        View.displayStringListAsTable(TEXTURE_LIST);
        while (true) {
            String texture = InputCollector.promptForString("""
                    
                    ~ Which texture would you like? ~
                    
                    - """);
            switch (texture.toLowerCase()) {
                case "1", "tweed" -> {
                    return "Tweed";
                }
                case "2", "heather" -> {
                    return "Heather";
                }
                case "3", "metallic strand", "metallic" -> {
                    return "Metallic Strand";
                }
                case "4", "roving" -> {
                    return "Roving";
                }
                case "5", "hand-spun", "hand spun", "handspun" -> {
                    return "Hand-Spun";
                }
                case "6", "sequin" -> {
                    return "Sequin";
                }
                default -> View.displayMessageToUser("Invalid selection, please enter a selection from the list.\n");
            }
        }
    }

    public static String processAccessory() {
        View.displayMessageToUser("~~ Accessories ~~");
        View.displayStringListAsTable(ACCESSORY_LIST);
        View.displayMessageToUser("(N) None");
        while (true) {
            String input = InputCollector.promptForString("""
                    
                    ~ Which accessory would you like? ~
                    
                    - """);
            switch (input.toLowerCase()) {
                case "1", "knitting needles", "needles" -> {
                    return "Knitting Needles";
                }
                case "2", "crochet hook", "hook" -> {
                    return "Crochet Hook";
                }
                case "3", "stitch markers", "markers" -> {
                    return "Stitch Markers";
                }
                case "4", "measuring tape" -> {
                    return "Measuring Tape";
                }
                case "5", "needle caps", "caps" -> {
                    return "Needle Caps";
                }
                case "6", "buttons" -> {
                    return "Buttons";
                }
                case "n", "none" -> {
                    View.displayMessageToUser("No accessories added.\n");
                    return null;
                }
                default -> View.displayMessageToUser("Invalid selection, please enter a selection from the list.\n");
            }
        }
    }

    public static List<String> processAccessories() {
        List<String> accessories = new ArrayList<>();
        String accessory = processAccessory();
        while (accessory != null) {
            accessories.add(accessory);
            if (!processAddAnotherAccessory()) {
                break;
            }
            accessory = processAccessory();
        }
        return accessories;
    }

    public static boolean processAddAnotherAccessory() {
        View.displayMessageToUser("""
                ~~ Another Accessory ~~
                (1) Yes
                (2) No""");
        while (true) {
            String another = InputCollector.promptForString("""
                    
                    ~ Would you like to add another accessory? ~
                    
                    - """);
            switch (another.toLowerCase()) {
                case "1", "yes", "y" -> {
                    return true;
                }
                case "2", "no", "n" -> {
                    return false;
                }
                default -> View.displayMessageToUser("Invalid selection, please enter a selection from the list.\n");
            }
        }
    }

    public static Kit processBuildKit() {
        Kit kit = new Kit();
        View.displayMessageToUser(kit.toString());
        return kit;
    }

    public static String processGetFiberWashScent() {
        View.displayMessageToUser("~~ Fiber Washes ~~");
        View.displayStringListAsTable(SCENTS_LIST);
        while (true) {
            String scent = InputCollector.promptForString("""
                    
                    ~ Which scent would you like? ~
                    
                    - """);
            switch (scent.toLowerCase()) {
                case "1", "yuzu and pine", "yuzu", "pine" -> {
                    return "Yuzu and Pine";
                }
                case "2", "peppermint" -> {
                    return "Peppermint";
                }
                case "3", "teakwood", "teak" -> {
                    return "Teakwood";
                }
                case "4", "lavender" -> {
                    return "Lavender";
                }
                case "5", "eucalyptus" -> {
                    return "Eucalyptus";
                }
                case "6", "unscented", "none" -> {
                    return "Unscented";
                }
                default -> View.displayMessageToUser("Invalid selection, please enter a selection from the list.\n");
            }
        }
    }

    public static String processGetFiberWashSize() {
        View.displayMessageToUser("~ Size ~");
        View.displayStringListAsTable(FIBER_WASH_SIZE_LIST);
        while (true) {
            String size = InputCollector.promptForString("""
                    
                    ~ Which size would you like? ~
                    
                    - """);
            switch (size.toLowerCase()) {
                case "1", "s", "small" -> {
                    return "Small";
                }
                case "2", "m", "medium" -> {
                    return "Medium";
                }
                case "3", "l", "large" -> {
                    return "Large";
                }
                default -> View.displayMessageToUser("Invalid selection, please enter a selection from the list.\n");
            }
        }
    }

    public static String processAddToolPouch() {
        View.displayMessageToUser("~~ Tool Pouch ~~");
        while (true) {
            String craft = InputCollector.promptForString("""
                    
                    ~ Which tool pouch would you like to add ~
                    (1) Knit
                    (2) Crochet
                    
                    - """);
            switch (craft.toLowerCase()) {
                case "1", "k", "knit" -> {
                    return "Knit";
                }
                case "2", "c", "crochet" -> {
                    return "Crochet";
                }
                default -> View.displayMessageToUser("Invalid selection, please enter a selection from the list.\n");
            }
        }
    }

    public static String processGetToolPouchCraft() {
        return processCraft();
    }

    public static String processFreebies() {
        View.displayMessageToUser("~~ Complimentary Gifts ~~");
        while (true) {
            String freebie = InputCollector.promptForString("""
                    
                    ~ Would you like a free care card and sample fiber wash? ~
                    (1) Both
                    (2) Care instructions card
                    (3) Sample fiber wash
                    (4) Neither
                    
                    - """);
            switch (freebie.toLowerCase()) {
                case "1", "both" -> {
                    return "Both";
                }
                case "2", "care card", "card" -> {
                    return "Care Card";
                }
                case "3", "fiber wash", "sample" -> {
                    return "Fiber Wash";
                }
                case "4", "neither", "none" -> {
                    return "Neither";
                }
                default -> View.displayMessageToUser("Invalid selection, please enter a selection from the list.\n");
            }
        }
    }

    public static boolean processAddCraftingClass(String craft, BigDecimal price) {
        View.displayMessageToUser("~~ Crafting Class ~~\n");
        View.displayMessageToUser("Learn to " + craft.toLowerCase() + " with a beginner class for $" + price + "!\n");
        while (true) {
            String choice = InputCollector.promptForString("""
                    
                    ~ Would you like to add the class to your order? ~
                    (1) Yes
                    (2) No
                    
                    - """);
            switch (choice.toLowerCase()) {
                case "1", "yes", "y" -> {
                    return true;
                }
                case "2", "no", "n" -> {
                    return false;
                }
                default -> View.displayMessageToUser("Invalid selection, please enter a selection from the list.\n");
            }
        }
    }

    public static String processGetCraftingClassCraft() {
        return processCraft();
    }

    public static boolean processCheckout(Order order) {
        if (order.getItems().isEmpty()) {
            View.displayMessageToUser("\nYour order is empty! Add something before checking out.\n");
            return false;
        }
        order.addFreebies();
        List<String> itemsStrings = order.getItems().stream().map(Component::toString).toList();
        View.displayMessageToUser("\n~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
        View.displayMessageToUser("  Order for " + order.getCustomerName() + "\n");
        View.displayMessageToUser("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n\n");
        View.displayStringListAsTable(itemsStrings);
        View.displayMessageToUser("");
        View.displayMessageToUser(String.format("%n%s          $%.2f%n%n", "ORDER TOTAL", order.getTotalPrice()));
        while (true) {
            String confirmation = InputCollector.promptForString("""
                    
                    (1) Confirm Checkout
                    (2) Cancel Order
                    
                    - """);
            if (confirmation.equals("1")) {
                ReceiptWriter.saveReceipt(order);
                View.displayMessageToUser("""
                        
                        Order complete!
                        Thank you for shopping with us today here at
                        THE FABLED CABLE!
                        """);
                return true;
            } else if (confirmation.equals("2")) {
                View.displayMessageToUser("\nOrder cancelled.\n");
                return true;
            } else {
                View.displayMessageToUser("Invalid selection, please enter 1 to confirm or 2 to cancel.\n");
            }
        }
    }
}
