package com.pluralsight.ui;

public class UserInterface {
    private View view = new View();
    private String userChoice;

    public void runHomeScreen() {
        view.displayHomeScreen();
        userChoice = "TODO"; // promptForString();
        switch (userChoice) {
            // case "1" -> runOrderScreen();
             // case "0" -> view.displayExitMessage();
        }
    }

    public void runOrderScreen() {
        view.displayOrderScreen();
        userChoice = "TODO"; // promptForString();
        switch (userChoice) {
            case "1" -> System.out.println("TODO: runKitBuildingScreen()");
            case "2" -> System.out.println("TODO: addFiberWash()"); // addFiberWash() and addToolPouch() should call a common method
            case "3" -> System.out.println("TODO: addToolPouch()");
            case "4" -> System.out.println("TODO: checkout()");
            case "0" -> System.out.println("TODO: Discard order, return to home screen");
        }
    }
}
