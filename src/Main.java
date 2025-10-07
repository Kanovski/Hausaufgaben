import java.util.HashMap;
import java.util.Scanner;

public class InventoryManager {

    public static void main(String[] args) {
        HashMap<String, Product> inventory = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Welcome to Object-Oriented Inventory System");

        while (running) {
            System.out.println("\nAvailable Commands:");
            System.out.println("add <product name> <quantity> <price>");
            System.out.println("sell <product name> <quantity>");
            System.out.println("stock");
            System.out.println("restock <product name> <quantity>");
            System.out.println("discount <product name> <percentage>");
            System.out.println("expire <product name> <YYYY-MM-DD>");
            System.out.println("exit");
            System.out.print("\nEnter command: ");

            String input = scanner.nextLine();
            String[] parts = input.split(" ");
            String command = parts[0].toLowerCase();

            switch (command) {
                case "add":
                    if (parts.length < 4) {
                        System.out.println("Usage: add <name> <qty> <price>");
                        break;
                    }
                    String name = parts[1];
                    int qty = Integer.parseInt(parts[2]);
                    double price = Double.parseDouble(parts[3]);

                    if (inventory.containsKey(name)) {
                        inventory.get(name).restock(qty);
                    } else {
                        inventory.put(name, new Product(name, qty, price));
                    }
                    System.out.println("Product added/updated.");
                    break;

                case "sell":
                    name = parts[1];
                    qty = Integer.parseInt(parts[2]);

                    Product sellProduct = inventory.get(name);
                    if (sellProduct == null) {
                        System.out.println("Product not found.");
                    } else if (!sellProduct.sell(qty)) {
                        System.out.println("Not enough quantity.");
                    } else {
                        System.out.println("Sold " + qty + " of " + name);
                    }
                    break;

                case "restock":
                    name = parts[1];
                    qty = Integer.parseInt(parts[2]);
                    Product restockProduct = inventory.get(name);
                    if (restockProduct != null) {
                        restockProduct.restock(qty);
                        System.out.println(name + " restocked by " + qty);
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;

                case "discount":
                    name = parts[1];
                    double discount = Double.parseDouble(parts[2]);
                    Product discountProduct = inventory.get(name);
                    if (discountProduct != null) {
                        discountProduct.applyDiscount(discount);
                        System.out.println("Discount applied to " + name);
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;

                case "expire":
                    name = parts[1];
                    String expiryDate = parts[2];
                    Product expProduct = inventory.get(name);
                    if (expProduct != null) {
                        expProduct.setExpiryDate(expiryDate);
                        System.out.println("Expiry set for " + name);
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;

                case "stock":
                    if (inventory.isEmpty()) {
                        System.out.println("Inventory is empty.");
                    } else {
                        System.out.println("\n--- Current Inventory ---");
                        for (Product p : inventory.values()) {
                            System.out.println(p);
                        }
                    }
                    break;

                case "exit":
                    running = false;
                    System.out.println("Exiting system. Goodbye!");
                    break;

                default:
                    System.out.println("Unknown command.");
            }
        }

        scanner.close();
    }
}
