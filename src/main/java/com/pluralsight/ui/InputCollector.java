package com.pluralsight.ui;

import java.util.Scanner;

public class InputCollector {
    private static final Scanner scanner = new Scanner(System.in);

    public static void pressEnterToContinue() {
        View.displayMessageToUser("\nPress enter to return to the menu...");
        scanner.nextLine();
    }

    public static String promptForString() {
        return promptForString("");
    }

    public static String promptForString(String prompt) {
        while (true) {
            if (!prompt.isEmpty()) {
                View.displayMessageToUser(prompt);
            }
            String userInput = scanner.nextLine().trim();
            if (validateStringInput(userInput)) {
                return userInput;
            }
        }
    }

    private static boolean validateStringInput(String input) {
        if (input.isEmpty()) {
            View.displayMessageToUser("Input not recorded! Please try again.");
            return false;
        } else {
            return true;
        }
        // TODO: Try/Catch?
    }

    public static boolean promptForCake(String prompt) {
        String userInput = promptForString(prompt);
        return switch (userInput.toLowerCase()) {
            case "y" -> true;
            case "n" -> false;
            //default -> View.displayMessageToUser("Invalid selection, please enter 'y' to have your yarn caked or 'n' to skip.");
            default -> throw new IllegalStateException("Unexpected value: " + userInput.toLowerCase());
        };
    }
}
