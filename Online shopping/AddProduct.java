import java.io.*;
import java.util.*;

public class AddProduct {
    public void addProduct() throws InterruptedException {
        Scanner scn = new Scanner(System.in);
        String fileName = "product.txt";
        List<Product> products = new ArrayList<>();

        // Read existing data
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 9) {
                    Product p = new Product(parts[0], parts[1], parts[2], parts[3],
                            parts[4], parts[5], parts[6], parts[7], parts[8]);
                    products.add(p);
                }
            }
        } catch (IOException e) {
            // No file? Start fresh
        }
        cls();
        System.out.println("=== Add New Product ===");
        System.out.println("Choose category:");
        System.out.println("1. Oppo");
        System.out.println("2. iPhone");
        System.out.println("3. Samsung");
        System.out.println("\n4. Back");
        System.out.print("Enter choice (1-4): ");
        int choice = scn.nextInt();
        scn.nextLine(); // consume newline

        String prefix = "";
        switch (choice) {
            case 1:
                prefix = "O";
                break;
            case 2:
                prefix = "I";
                break;
            case 3:
                prefix = "S";
                break;
            case 4:
                StaffMain staff = new StaffMain();
                staff.staffMain();
                break;
            default:
                System.out.println("Invalid category. Exiting.");
                return;
        }

        System.out.print("\nEnter product name : ");
        String name = scn.nextLine();
        while (true) {
            if (name.isEmpty()) {
                System.out.println("Product name cannot be empty. Exiting.");
                return;
            }
            break;
        }

        double price = 0;
        System.out.print("Enter price (RM)   : ");
        while (true) {
            try {
                price = scn.nextDouble();
                if (price <= 0) {
                    System.out.println("Price must be greater than 0. Try again.");
                } else {
                    scn.nextLine(); // consume newline
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid price.");
                scn.nextLine(); // clear invalid input
            }
    
        }
        System.out.print("Enter quantity/unit: ");
        String unit = scn.nextLine();

        // OS choice
        String os = "";
        if (prefix.equals("I")) {
            os = "iOS";
        } else {
            os = "Android";
        }

        // Storage
        String storage = "";
        String[] storageOptions = { "64", "128", "256", "512" };
        while (true) {
            System.out.println("Choose storage capacity (GB):");
            for (int i = 0; i < storageOptions.length; i++) {
                System.out.println((i + 1) + ". " + storageOptions[i] + "GB");
            }
            System.out.print("Enter choice (1-" + storageOptions.length + "): ");
            String c = scn.nextLine().trim();

            try {
                int index = Integer.parseInt(c) - 1;
                if (index >= 0 && index < storageOptions.length) {
                    storage = storageOptions[index];
                    break;
                }
            } catch (NumberFormatException ignored) {
            }

            System.out.println("Invalid input. Please enter a number between 1 and " + storageOptions.length + ".");
        }

        // RAM choice
        String ram = "";
        String[] ramOptions = { "2", "6", "8", "12", "16" };
        while (true) {
            System.out.println("Choose RAM:");
            for (int i = 0; i < ramOptions.length; i++) {
                System.out.println((i + 1) + ". " + ramOptions[i] + "GB");
            }
            System.out.print("Enter choice (1-5): ");
            String c = scn.nextLine().trim();

            try {
                int index = Integer.parseInt(c) - 1;
                if (index >= 0 && index < ramOptions.length) {
                    ram = ramOptions[index];
                    break;
                }
            } catch (NumberFormatException ignored) {
            }

            System.out.println("Invalid input. Please enter a number between 1 and 5.");
        }

        // Battery
        String battery = "";
        String[] batteryOptions = { "2000", "3200", "3349", "4000", "4422", "4600", "5000", "6000" };
        while (true) {
            System.out.println("Choose battery capacity (mAh):");
            for (int i = 0; i < batteryOptions.length; i++) {
                System.out.println((i + 1) + ". " + batteryOptions[i] + "mAh");
            }
            System.out.println((batteryOptions.length + 1) + ". Other (type manually)");
            System.out.print("Enter choice (1-" + (batteryOptions.length + 1) + "): ");
            String c = scn.nextLine().trim();// remove spaces

            try {
                int index = Integer.parseInt(c) - 1;
                if (index >= 0 && index < batteryOptions.length) {
                    battery = batteryOptions[index];
                    break;
                } else if (index == batteryOptions.length) {
                    System.out.print("Enter custom battery capacity (numbers only, no mAh): ");
                    battery = scn.nextLine().trim();
                    if (battery.matches("\\d+"))
                        break;
                }
            } catch (NumberFormatException ignored) {
            }

            System.out.println("Invalid input. Try again.");
        }

        // Colour choice
        String[] mainColors = { "Black", "White", "Blue", "Red", "Green", "Yellow", "Purple" };
        String colour = "";
        while (true) {
            System.out.println("Choose colour:");
            for (int i = 0; i < mainColors.length; i++) {
                System.out.println((i + 1) + ". " + mainColors[i]);
            }
            System.out.println((mainColors.length + 1) + ". Other (type manually)");
            System.out.print("Enter choice (1-" + (mainColors.length + 1) + "): ");
            String c = scn.nextLine().trim();

            try {
                int index = Integer.parseInt(c);
                if (index >= 1 && index <= mainColors.length) {
                    colour = mainColors[index - 1];
                    break;
                } else if (index == mainColors.length + 1) {
                    System.out.print("Enter custom colour: ");
                    colour = scn.nextLine().trim();
                    break;
                }
            } catch (NumberFormatException ignored) {
            }

            System.out.println("Invalid input. Please enter a number between 1 and " + (mainColors.length + 1));
        }

        // Generate ID
        String newId = generateNextId(products, prefix);

        // Create new product
        Product newProduct = new Product(newId, name, String.format("%.2f", price), unit, os, storage, ram, battery, colour);
        products.add(newProduct);

        cls();
        System.out.println("\n=== Product Details Entered ===");
        System.out.println("Product ID     : " + newProduct.getId());
        System.out.println("Name           : " + newProduct.getName());
        System.out.printf("Price (RM)     : " + String.format("%.2f\n", newProduct.getPrice()));
        System.out.println("Quantity       : " + newProduct.getUnit());
        System.out.println("OS             : " + newProduct.getOs());
        System.out.println("Storage (GB)   : " + storage);
        System.out.println("RAM (GB)       : " + ram);
        System.out.println("Battery (mAh)  : " + battery);
        System.out.println("Color          : " + colour);
        System.out.println("===============================");
        System.out.print("Comfirm add new product? (Press Enter to continue, type N to cancel): ");

        String input = scn.nextLine();

        if (input.isEmpty()) {
            // Sort by ID (ascending)
            //products.add(newProduct);

            // 3. Sort by brand and ID
            products.sort(Comparator
                    .comparing((Product p) -> p.getId().substring(0, 1))
                    .thenComparingInt(p -> Integer.parseInt(p.getId().substring(1))));

            // 4. Rewrite all products back to file
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
                for (Product p : products) {
                    writer.write(p.getId() + "|" + p.getName() + "|" + String.format("%.2f", p.getPrice())
                            + "|" + p.getUnit() + "|" + p.getOs() + "|" + p.getStorage()
                            + "|" + p.getRam() + "|" + p.getBattery() + "|" + p.getColour());
                    writer.newLine();
                }
                System.out.println("Product added and data rewritten. New ID: " + newProduct.getId());
            } catch (IOException e) {
                System.out.println("Error writing to file: " + e.getMessage());
            }

        } else {
            System.out.println("\n\u001B[31mCancelled.\u001B[0m");
            System.out.print("Press Enter to continue...");
            scn.nextLine();
            return; // exits the method
        }
        addProduct();
    }

    private static String generateNextId(List<Product> products, String prefix) {
        int max = 0;
        for (Product p : products) {
            if (p.getId().startsWith(prefix)) {
                try {
                    int num = Integer.parseInt(p.getId().substring(1));
                    if (num > max)
                        max = num;
                } catch (NumberFormatException ignored) {
                }
            }
        }
        return prefix + String.format("%04d", max + 1);
    }

    public static void cls() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
