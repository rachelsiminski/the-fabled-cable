package com.pluralsight.ui;

import java.util.Scanner;

public class InputCollector {
    private static final Scanner scanner = new Scanner(System.in);

    public static void pressEnterToContinue() {
        View.displayMessageToUser("\nPress enter to return to the menu...");
        scanner.nextLine();
    }

    public static String promptForString() {
        String userInput = scanner.nextLine().trim();
        validateStringInput(userInput);
        return userInput;
    }

    public static String promptForString(String prompt) {
        View.displayMessageToUser(prompt);
        String userInput = scanner.nextLine().trim();
        validateStringInput(userInput);
        return userInput;
    }

    private static String validateStringInput(String input) {
        while (true) {
           if (input.isEmpty()) {
                View.displayMessageToUser("Your input wasn't recorded. Please try again!");
                continue;
            }
//            if (input.contains("|")) {
//                System.out.println("Please do not use '|', try again.");
//                continue;
//            }
            return input;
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
