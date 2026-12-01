package com.pluralsight.ui;

import com.pluralsight.model.Kit;
import com.pluralsight.model.Order;

public class UserInterface {
    private String userChoice;

    public void runHomeScreen() {
        View.displayHomeScreen();
        userChoice = InputCollector.promptForString();
        do {
            switch (userChoice) {
                case "1" -> runOrderScreen();
                case "0" -> View.displayMessageToUser("Thank you for joining us today!\nSee you next time!");
                default -> View.displayMessageToUser("Please enter 1 to start a New Order or 0 to Exit the Program.");
            }
        } while (!userChoice.equals("0"));
        InputCollector.pressEnterToContinue();
    }

    public void runOrderScreen() {
        Order newOrder = new Order(InputCollector.promptForString("Enter your name: \n\n- "));
        View.displayOrderScreen();
        userChoice = InputCollector.promptForString();
        do {
            switch (userChoice) {
                case "1" -> runKitBuildingScreen();
                case "2" -> System.out.println("TODO: addFiberWash()");
                // addFiberWash() and addToolPouch() should call a common method
                case "3" -> System.out.println("TODO: addToolPouch()");
                case "4" -> System.out.println("TODO: checkout()");
                case "0" -> View.displayMessageToUser("Order cancelled, returning to Home screen...");
                default -> View.displayMessageToUser("Please enter a number 1 through 4 to Build Order, or 0 to Cancel Order.");
            }
        } while (!userChoice.equals("0"));
        InputCollector.pressEnterToContinue();
    }

    public void runKitBuildingScreen() { // I don't like this method right now, but I'll come back to it
        View.displayKitBuildingScreen();
        userChoice = InputCollector.promptForString();
//        while (!userChoice.equals("0")) {
//            switch (userChoice) {
//                case "1" -> System.out.println("TODO: prompt for size");
//                case "2" -> System.out.println("TODO: prompt for craft");
//                case "3" -> System.out.println("TODO: prompt for pattern");
//                case "4" -> System.out.println("TODO: prompt for fiber");
//                case "5" -> System.out.println("TODO: prompt for color");
//                case "6" -> System.out.println("TODO: prompt for texture");
//                case "7" -> System.out.println("TODO: prompt for Accessories");
//                case "8" -> System.out.println("TODO: prompt for cake");
//                case "0" -> View.displayMessageToUser("Kit build cancelled. Returning to Order Screen...");
//                default -> View.displayMessageToUser("Please enter a number 1 through 8 to Build Kit, or 0 the Cancel Kit Build.");
//            }
//        }
        InputCollector.pressEnterToContinue();
    }

}
