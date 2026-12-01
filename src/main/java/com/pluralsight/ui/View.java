package com.pluralsight.ui;

import com.pluralsight.model.Pattern;

public class View {

    public static void displayBanner() {
        System.out.println("""
                ,---------. .---.  .---.     .-''-.           ________    ____     _______     .---.       .-''-.   ______                 _______      ____     _______     .---.       .-''-.  \s
                \\          \\|   |  |_ _|   .'_ _   \\         |        | .'  __ `. \\  ____  \\   | ,_|     .'_ _   \\ |    _ `''.            /   __  \\   .'  __ `. \\  ____  \\   | ,_|     .'_ _   \\ \s
                 `--.  ,---'|   |  ( ' )  / ( ` )   '        |   .----'/   '  \\  \\| |    \\ | ,-./  )    / ( ` )   '| _ | ) _  \\          | ,_/  \\__) /   '  \\  \\| |    \\ | ,-./  )    / ( ` )   '\s
                    |   \\   |   '-(_{;}_). (_ o _)  |        |  _|____ |___|  /  || |____/ / \\  '_ '`) . (_ o _)  ||( ''_'  ) |        ,-./  )       |___|  /  || |____/ / \\  '_ '`) . (_ o _)  |\s
                    :_ _:   |      (_,_) |  (_,_)___|        |_( )_   |   _.-`   ||   _ _ '.  > (_)  ) |  (_,_)___|| . (_) `. |        \\  '_ '`)        _.-`   ||   _ _ '.  > (_)  ) |  (_,_)___|\s
                    (_I_)   | _ _--.   | '  \\   .---.        (_ o._)__|.'   _    ||  ( ' )  \\(  .  .-' '  \\   .---.|(_    ._) '         > (_)  )  __ .'   _    ||  ( ' )  \\(  .  .-' '  \\   .---.\s
                   (_(=)_)  |( ' ) |   |  \\  `-'    /        |(_,_)    |  _( )_  || (_{;}_) | `-'`-'|___\\  `-'    /|  (_.\\.' /         (  .  .-'_/  )|  _( )_  || (_{;}_) | `-'`-'|___\\  `-'    /\s
                    (_I_)   (_{;}_)|   |   \\       /         |   |     \\ (_ o _) /|  (_,_)  /  |        \\\\       / |       .'           `-'`-'     / \\ (_ o _) /|  (_,_)  /  |        \\\\       / \s
                    '---'   '(_,_) '---'    `'-..-'          '---'      '.(_,_).' /_______.'   `--------` `'-..-'  '-----'`               `._____.'   '.(_,_).' /_______.'   `--------` `'-..-'  \s
                """);
    }

    public static void displayHomeScreen() {
        displayBanner();
        System.out.println("""
                ~~~~ Welcome to The Fabled Cable ~~~~
                
                
                ~~ Home ~~
                (1) New Order
                (0) Exit
                
                Enter your selection: 
                
                - """);
    }

    public static void displayOrderScreen() {
        System.out.println("""
                
                ~~ New Order ~~
                (1) Build New Kit
                (2) Add Fiber Wash
                (3) Add Tool Pouch
                (4) Checkout
                (0) Cancel Order
                
                Enter your selection:
                
                - """);
    }

    public static void displayKitBuildingScreen() {
        System.out.println("""
                
                ~~ Kit Builder ~~
                (1) Select Size
                (2) Select Craft
                (3) Select Pattern
                (4) Select Fiber
                (5) Select Color
                (6) Select Texture
                (7) Select Accessories
                (8) Cake It?
                (0) Save Kit and Return
                
                Enter your selection:
                
                - """);
    }

    public static void displayPatterns() {
        System.out.println("~~ Patterns ~~");
        System.out.println();
        for (String pattern : Processor.formatPatternsList()) {
            System.out.println(pattern);
        }
    }

    public static void displayMessageToUser(String message) {
        System.out.println(message);
    }
}
