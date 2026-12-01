package com.pluralsight.ui;

public class Processor {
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
