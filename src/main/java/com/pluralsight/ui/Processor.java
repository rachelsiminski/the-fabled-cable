package com.pluralsight.ui;

import com.pluralsight.model.Component;
import com.pluralsight.model.Kit;
import com.pluralsight.model.Pattern;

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
    private static final List<String> FIBER_WASH_SIZE_LIST = List.of("Sample", "Small", "Medium", "Large");

    public static List<Pattern> getPatternsList() {
        return PATTERN_LIST;
    }

    public static List<String> getColorList() {
        return COLOR_LIST;
    }

    public static List<String> getTextureList() {
        return TEXTURE_LIST;
    }

    public static List<String> getAccessoryList() {
        return ACCESSORY_LIST;
    }
    public static List<String> getScentsList() {
        return SCENTS_LIST;
    }

    public static List<String> getFiberWashSizeList() {
        return FIBER_WASH_SIZE_LIST;
    }

    public static List<String> formatPatternsList() {
        List<String> patternInfoList = new ArrayList<>();
        for (Pattern pattern : PATTERN_LIST) {
            patternInfoList.add(" ~ Name: " + pattern.getPatternName() +
                    ", Size: " + pattern.getPatternSize() + "\n");
        }
        return patternInfoList;
    }

    public static String processKitSize() {
        return InputCollector.promptForString("""
                ~ Which kit size would you like? ~
                Small, Medium, Large
                
                - """);
    }

    public static String processPattern() {
        View.displayMessageToUser("~~ Patterns ~~");
        View.displayStringListAsTable(formatPatternsList());
        String pattern = InputCollector.promptForString("""
                
                ~ Which pattern would you like? ~
                
                - """);
        return pattern;
    }

    public static String processFiber() {
        return InputCollector.promptForString("""
                
                ~ Which fiber would you like? ~
                
                - """);
    }

    public static boolean processIsCaked() {
        return InputCollector.promptForCake("""
                
                ~ Would you like to have your yarn wound into a cake? ~
                
                Please enter 'y' for yes, or 'n' for no.
                
                - """);
    }

    public static String processColor() {
        View.displayMessageToUser("~~ Colors ~~");
        View.displayStringListAsTable(COLOR_LIST);
        return InputCollector.promptForString("""
                
                ~ Which color would you like? ~
                
                - """);
        // TODO: Need color list because user can select the color for each yarn
    }

    public static String processTexture() {
        View.displayMessageToUser("~~ Textures ~~");
        View.displayStringListAsTable(TEXTURE_LIST);
        return InputCollector.promptForString("""
                
                ~ Which texture would you like? ~
                
                - """);
        // TODO: Need texture list because user can select the color for each yarn
    }

    public static String processAccessory() {
        View.displayMessageToUser("~~ Accessories ~~");
        View.displayStringListAsTable(ACCESSORY_LIST);
        return InputCollector.promptForString("""
                
                ~ Which accessory would you like? ~
                
                - """);
        // TODO: Need accessory list because user can select the color for each yarn
    }

    public static Kit processBuildKit() {
        return new Kit(processAccessory(), processKitSize(), processPattern(), processFiber(),
                processColor(), processTexture(), processIsCaked());
    }

    public static String processGetFiberWashScent() {
        View.displayMessageToUser("~~ Fiber Washes ~~");
        View.displayStringListAsTable(SCENTS_LIST);
        return InputCollector.promptForString("""
                
                ~ Which scent would you like? ~
                
                - """);
    }

    public static String processGetFiberWashSize() {
        View.displayMessageToUser("~ Size ~");
        View.displayStringListAsTable(FIBER_WASH_SIZE_LIST);
        return InputCollector.promptForString("""
                
                ~ Which size would you like? ~
                
                - """);
    }
}
