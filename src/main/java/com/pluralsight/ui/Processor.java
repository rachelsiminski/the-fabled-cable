package com.pluralsight.ui;

import com.pluralsight.model.Pattern;

import java.util.ArrayList;
import java.util.List;

public class Processor {
    private static List<Pattern> patterns;

    public static void initializePatternsList() {
        // TODO: Patterns list should be file?
        patterns = new ArrayList<>();
        patterns.add(new Pattern("Hat", "Small"));
        patterns.add(new Pattern("Scarf", "Small"));
        patterns.add(new Pattern("Amigurumi", "Medium"));
        patterns.add(new Pattern("Rug", "Medium"));
        patterns.add(new Pattern("Blanket", "Large"));
        patterns.add(new Pattern("Sweater", "Large"));
    }

    public static List<Pattern> getPatternsList() {
        return patterns;
    }

    public static List<String> formatPatternsList() {
        List<String> patternInfoList = new ArrayList<>();
        for (Pattern pattern : patterns) {
            patternInfoList.add(" ~ Name: " + pattern.getPatternName() + ", Size: " + pattern.getPatternSize() + "\n");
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
        View.displayPatterns();
        String pattern = InputCollector.promptForString("""
                
                ~ Which pattern would you like? ~
                
                - """);
        return pattern;
    }
    // String pattern, String fiber, String color, String texture, boolean isCaked
}
