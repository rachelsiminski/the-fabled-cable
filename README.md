# THE FABLED CABLE
This is a command line application for a yarn store called the Fabled Cable, which sells yarn kits, various accessories, fiber wash, tool pouches, and crafting classes.

### Key Features
- Kit builder
- Fiber wash (sample size and full size)
- Tool pouches
- Crafting classes
- Build an order
- Generate new receipt for each order with checkout

### How to Run it
1. Open the-fabled-cable.java
2. Open App.java and press run
3. The home screen will display, with the store banner at the top. Type selection and hit enter.
4. In Order screen, type selection and hit enter
5. In kit builder, type in selections for each prompt and hit enter
6. Add fiber wash, tool pouch, or crafting class if desired. (Crafting class is discounted when bundled with a kit!)
7. When order is complete, select checkout and confirm the order to close out the transaction and generate a new receipt.
8. If at any point you want to cancel the order, just select the option to cancel and the order will be deleted. (You may still start a new order if desired)
9. After check out you are welcome to start a new order, or you may exit the program!
10. Happy Crafting!

### Interesting Code
```java
public Kit() {
        this.accessoryList = new ArrayList<>();
        this.kitSize = Processor.processKitSize();
        this.craft = Processor.processCraft();
        for (String accessoryName : Processor.processAccessories()) {
            accessoryList.add(new Accessory(accessoryName, calculateAccessorySize()));
        }
        this.pattern = Processor.processPattern();
        this.fiber = Processor.processFiber();
        this.color = Processor.processColor();
        this.texture = Processor.processTexture();
        this.isCaked = Processor.processIsCaked();
    }
```
```java
private boolean discountExistingClass() {
        boolean discounted = false;
        for (Object item : items) {
            if (item instanceof CraftingClass) {
                CraftingClass craftingClass = (CraftingClass) item;
                if (!craftingClass.isBundled() && craftingClass.getCraft().equals(kit.getCraft())) {
                    craftingClass.setBundled(true);
                    discounted = true;
                    break;
                }
            }
        }
        return discounted;
    }
```
```java
public static boolean processCheckout(Order order) {
        if (order.getItems().isEmpty()) {
            View.displayMessageToUser("\nYour order is empty! Add something before checking out.\n");
            return false;
        }
        order.addFreebies();
        List<String> itemsStrings = order.getItems().stream().map(Object::toString).toList();
        View.displayMessageToUser("\n~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
        View.displayMessageToUser("  Order for " + order.getCustomerName() + "\n");
        View.displayMessageToUser("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~\n\n");
        View.displayStringListAsTable(itemsStrings);
        View.displayMessageToUser("");
        View.displayMessageToUser(String.format("%n%s          $%.2f%n%n", "ORDER TOTAL", order.getTotalPrice()));
        while (true) {
            String confirmation = InputCollector.promptForString("""
                    
                    (1) Confirm Checkout
                    (2) Cancel Order
                    
                    - """);
            if (confirmation.equals("1")) {
                ReceiptWriter.saveReceipt(order);
                View.displayMessageToUser("""
                        
                        Order complete!
                        Thank you for shopping with us today here at
                        THE FABLED CABLE!
                        """);
                return true;
            } else if (confirmation.equals("2")) {
                View.displayMessageToUser("\nOrder cancelled.\n");
                return true;
            } else {
                View.displayMessageToUser("Invalid selection, please enter 1 to confirm or 2 to cancel.\n");
            }
        }
    }
```


### Diagrams
![Screens map diagram](images/tfc-screens-map.png)
![Output](images/tfc-output1.png)
![Output](images/tfc-output2.png)
![Output](images/tfc-output3.png)
![Output](images/tfc-output4.png)
![Output](images/tfc-output5.png)
![Output](images/tfc-output6.png)
![Output](images/tfc-output7.png)
![Output](images/tfc-output8.png)
![Output](images/tfc-output9.png)
![Interesting code](images/kit-constructor.png)
![Interesting code](images/discount-class-bundle.png)
![Interesting code](images/display-order.png)
![Ecalidraw UML diagram](images/tfc-excalidraw.png)