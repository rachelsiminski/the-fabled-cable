package com.pluralsight.ui;

import com.pluralsight.model.Kit;
import com.pluralsight.model.Order;

import java.util.List;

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
        System.out.print("""
                ~~~~ Welcome to The Fabled Cable ~~~~
                
                
                ~~ Home ~~
                (1) New Order
                (0) Exit
                
                Enter your selection: 
                
                - """);
    }

    public static void displayOrderScreen() {
        System.out.print("""
                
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
        System.out.print("""
                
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

    public static void displayStringListAsTable(List<String> list) {
        System.out.println();
        for (int i = 0; i < list.size(); i++) {
            System.out.printf("(%d) %s%n", i, list.get(i));
        }
    }

    public static void displayMessageToUser(String message) {
        System.out.print(message);
    }

    public static void displayKitAsCard(Kit kit) {
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("~~~ Your Kit ~~~");
        System.out.printf("~ Craft: %s ~%n", kit.getCraft());
        System.out.printf("~ Accessory: %s ~%n", kit.getAccessory());
        System.out.printf("~ Size:      %s ~%n", kit.getKitSize());
        System.out.printf("~ Pattern:   %s ~%n", kit.getPattern());
        System.out.printf("~ Fiber:     %s ~%n", kit.getFiber());
        System.out.printf("~ Color:     %s ~%n", kit.getColor());
        System.out.printf("~ Texture:   %s ~%n", kit.getTexture());
        System.out.printf("~ Caked:     %s ~%n", kit.isCaked());
        System.out.printf("~ Price:     $%.2f ~%n", kit.getPrice());
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
    }
}
