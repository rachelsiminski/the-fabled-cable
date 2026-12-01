package com.pluralsight.ui;

import java.util.Scanner;

public class InputCollector {
    private final Scanner scanner = new Scanner(System.in);

    public void pressEnterToContinue() {
        System.out.println();
        System.out.println("Press enter to return to the menu...");
        scanner.nextLine();
    }

    public String promptForString(String prompt) {
        String userInput = scanner.nextLine().trim();
        validateStringInput(userInput);
        return userInput;
    }

    private String validateStringInput(String input) {
        while (true) {
           if (input.isEmpty()) {
                //view.displayMessageToUser("Your input wasn't recorded. Please try again!");
                continue;
            }
//            if (input.contains("|")) {
//                System.out.println("Please do not use '|', try again.");
//                continue;
//            }
            return input;
        }
    }
}
