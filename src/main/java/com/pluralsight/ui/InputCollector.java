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

    public static boolean promptForYesNo(String prompt) {
        while (true) {
            String userInput = promptForString(prompt).toLowerCase();
            if (validateYesNoInput(userInput)) {
                return userInput.equals("y");
            }
        }
    }

    private static boolean validateYesNoInput(String input) {
        if (input.equals("y") || input.equals("n")) {
            return true;
        } else {
            View.displayMessageToUser("Invalid selection, please enter 'y' for yes or 'n' for no.\n");
            return false;
        }
    }
}
