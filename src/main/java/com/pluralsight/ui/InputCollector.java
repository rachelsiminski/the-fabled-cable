package com.pluralsight.ui;

import java.util.Scanner;

public class InputCollector {
    private final Scanner scanner = new Scanner(System.in);

    public void pressEnterToContinue() {
        System.out.println();
        System.out.println("Press enter to return to the menu...");
        scanner.nextLine();
    }
}
