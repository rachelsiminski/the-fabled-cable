package com.pluralsight.ui;

import com.pluralsight.model.Kit;
import com.pluralsight.model.Order;

public class UserInterface {
    private String userChoice;
    private Order newOrder;

    public void runHomeScreen() {
        do {
            View.displayHomeScreen();
            userChoice = InputCollector.promptForString();
            View.displayMessageToUser("\n");
            switch (userChoice) {
                case "1" -> runOrderScreen();
                case "0" -> View.displayMessageToUser("Thank you for joining us today!\nSee you next time!");
                default -> View.displayMessageToUser("Please enter 1 to start a New Order or 0 to Exit the Program.");
            }
        } while (!userChoice.equals("0"));
    }

    public void runOrderScreen() {
        newOrder = new Order(InputCollector.promptForString("Enter your name: \n\n- "));
        String choice;
        do {
            View.displayOrderScreen();
            choice = InputCollector.promptForString();
            switch (choice) {
                case "1" -> runKitBuildingScreen();
                case "2" -> newOrder.addFiberWash();
                case "3" -> newOrder.addToolPouch();
                case "4" -> newOrder.addCraftingClass();
                case "5" -> {
                    if (newOrder.checkout(newOrder)) {
                        choice = "0";
                    }
                }
                case "0" -> {
                    newOrder = null;
                    View.displayMessageToUser("Order cancelled, returning to Home screen...");
                }
                default -> View.displayMessageToUser("Please enter a number 1 through 5 to Build Order, or 0 to Cancel Order.");
            }
            if (!choice.equals("0") && !newOrder.getItems().isEmpty()) {
                View.displayMessageToUser("\n" + newOrder + "\n");
            }
            View.displayMessageToUser("\n");
        } while (!choice.equals("0"));
    }

    public void runKitBuildingScreen() {
        View.displayKitBuildingScreen();
        View.displayMessageToUser("\n");
        newOrder.buildKit();
    }

}
