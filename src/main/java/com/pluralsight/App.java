package com.pluralsight;

import com.pluralsight.ui.UserInterface;
import com.pluralsight.ui.View;

public class App {
    public static void main(String[] args) {
        View.displayBanner();
        UserInterface ui = new UserInterface();
        ui.runHomeScreen();
    }
}

