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
            switch (userChoice) {
                case "1" -> runOrderScreen();
                case "0" -> View.displayMessageToUser("Thank you for joining us today!\nSee you next time!");
                default -> View.displayMessageToUser("Please enter 1 to start a New Order or 0 to Exit the Program.");
            }
        } while (!userChoice.equals("0"));
    }

    public void runOrderScreen() {
        newOrder = new Order(InputCollector.promptForString("Enter your name: \n\n- "));
        do {
            View.displayOrderScreen();
            userChoice = InputCollector.promptForString();
            switch (userChoice) {
                case "1" -> runKitBuildingScreen();
                case "2" -> newOrder.addFiberWash();
                case "3" -> newOrder.addToolPouch();
                case "4" -> System.out.println("TODO: checkout()");
                case "0" -> View.displayMessageToUser("Order cancelled, returning to Home screen...");
                default -> View.displayMessageToUser("Please enter a number 1 through 4 to Build Order, or 0 to Cancel Order.");
            }
        } while (!userChoice.equals("0"));
    }

    public void runKitBuildingScreen() { // I don't like this method right now, but I'll come back to it
        do {
            View.displayKitBuildingScreen();
            userChoice = InputCollector.promptForString();
            switch (userChoice) {
                case "1" -> Processor.processKitSize();
                case "2" -> Processor.processCraft();
                case "3" -> Processor.processPattern();
                case "4" -> Processor.processFiber();
                case "5" -> Processor.processColor();
                case "6" -> Processor.processTexture();
                case "7" -> Processor.processAccessory();
                case "8" -> Processor.processIsCaked();
                case "0" -> View.displayMessageToUser("Kit build cancelled. Returning to Order Screen...");
                default -> View.displayMessageToUser("Please enter a number 1 through 8 to Build Kit, or 0 the Cancel Kit Build.");
            }
            newOrder.buildKit();
        } while (!userChoice.equals("0"));
    }

}
