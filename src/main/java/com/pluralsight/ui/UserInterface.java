package com.pluralsight.ui;

public class UserInterface {
    private View view = new View();
    private InputCollector inputCollector = new InputCollector();
    private String userChoice;

    public void runHomeScreen() {
        view.displayHomeScreen();
        userChoice = "TODO"; // promptForString();
        while (!userChoice.equals("0")) {
            switch (userChoice) {
                case "1" -> runOrderScreen();
                case "0" -> view.displayExitMessage("Thank you for joining us today!\nSee you next time!");
            }
        }
        inputCollector.pressEnterToContinue();
    }

    public void runOrderScreen() {
        view.displayOrderScreen();
        userChoice = "TODO"; // promptForString();
        while (!userChoice.equals("0")) {
            switch (userChoice) {
                case "1" -> System.out.println("TODO: runKitBuildingScreen()");
                case "2" -> System.out.println("TODO: addFiberWash()");
                // addFiberWash() and addToolPouch() should call a common method
                case "3" -> System.out.println("TODO: addToolPouch()");
                case "4" -> System.out.println("TODO: checkout()");
                case "0" -> System.out.println("TODO: Discard order, return to home screen");
            }
        }
        inputCollector.pressEnterToContinue();
    }

    public void runKitBuildingScreen() {
        view.displayKitBuildingScreen();
        userChoice = "TODO"; // promptForString();
        while (!userChoice.equals("0")) {
            switch (userChoice) {
                case "1" -> System.out.println("TODO: prompt for size");
                case "2" -> System.out.println("TODO: prompt for craft");
                case "3" -> System.out.println("TODO: prompt for pattern");
                case "4" -> System.out.println("TODO: prompt for fiber");
                case "5" -> System.out.println("TODO: prompt for color");
                case "6" -> System.out.println("TODO: prompt for texture");
                case "7" -> System.out.println("TODO: prompt for Accessories");
                case "8" -> System.out.println("TODO: prompt for cake");
                case "0" -> view.displayExitMessage("Kit build cancelled. Returning to Order Screen...");
            }
        }
        inputCollector.pressEnterToContinue();
    }
}
