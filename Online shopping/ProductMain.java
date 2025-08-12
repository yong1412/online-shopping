import java.io.*;
import java.util.*;

public class ProductMain {
    Session session = new Session();
    String PRODUCT_FILE_PATH = "product.txt";
    String newValue = "";

    public void productMain(int option) throws InterruptedException {
        String brandPrefix = "";
        String brandName = "";
        switch (option) {
            case 1:
                brandPrefix = "O";
                brandName = "Oppo";
                break;
            case 2:
                brandPrefix = "I";
                brandName = "iPhone";
                break;
            case 3:
                brandPrefix = "S";
                brandName = "Samsung";
                break;
            default:
                System.out.println("\u001B[31mInvalid option.\u001B[0m");
                Thread.sleep(500);
                return;
        }

        List<Product> productList = new ArrayList<>();

        // Read product.txt
        try (BufferedReader br = new BufferedReader(new FileReader(PRODUCT_FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p[0].startsWith(brandPrefix)) {
                    Product product = new Product(
                            p[0], p[1], p[2], p[3], p[4],
                            p[5], p[6], p[7], p[8]);
                    productList.add(product);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading product.txt: " + e.getMessage());
            return;
        }

        // Display product sale menu
        cls();
        displayProductSaleMenu(productList);

        // Let user choose product
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter product number to view (1-" + productList.size() + "): ");
        int choice = scn.nextInt();
        String proId = "";
        if (choice >= 1 && choice <= productList.size()) {
            Product selected = productList.get(choice - 1);
            cls();
            System.out.println("\n===== Product Details =====");
            System.out.println("Name     : " + selected.getName());
            System.out.println("Price    : RM" + String.format("%.2f", selected.getPrice()));
            System.out.println("Quantity : " + selected.getUnit() + " left");
            System.out.println("Category : " + brandName);
            System.out.println("OS       : " + selected.getOs());
            System.out.println("Storage  : " + selected.getStorage() + " GB");
            System.out.println("RAM      : " + selected.getRam() + " GB");
            System.out.println("Battery  : " + selected.getBattery() + " mAh");
            System.out.println("Color    : " + selected.getColour());
            System.out.println("===========================");
            proId = selected.getId();

        } else if (choice == 0) {
            new AShoppingMenu().shoppingMenu();

        } else {
            System.out.println("\u001B[31mInvalid selection.\u001B[0m");
            Thread.sleep(500);
            cls();
            productMain(option);
            return;
        }

        System.out.print("Add itme to cart? (Y/N): ");
        String addToCart = scn.next().trim().toUpperCase();
        if (addToCart.equals("Y")) {
            if (session.getUser().equals("Guest")) {
                System.out.println("\u001B[31mYou need to login first!\u001B[0m");
                Thread.sleep(900);
                // Optionally, redirect to login
                // new Login().login();
                productMain(option);
                return;
            }
            System.out.println("\u001B[32mItem added to cart.\u001B[0m"); // Green text
            // Add to cart function
            CartMain cart = new CartMain();
            cart.addToCart(proId);
            Thread.sleep(1000);
        } else {
            System.out.println("\u001B[31mReturning back...\u001B[0m"); // Red text
            Thread.sleep(500);
            productMain(option);
            return;
        }
    }

    public static void displayProductSaleMenu(List<Product> list) {

        System.out.println("\n============================ Product Sale Menu ============================\n");

        int count = 0;
        for (int i = 0; i < list.size(); i++) {
            Product p = list.get(i);
            System.out.printf(" [%2d] %-25s", (i + 1), p.getName());
            count++;

            if (count % 3 == 0 || i == list.size() - 1) {
                System.out.println();
                int start = i - (count % 3 == 0 ? 2 : (count - 1));
                for (int j = start; j <= i; j++) {
                    Product pj = list.get(j);
                    System.out.printf("      Price: RM%-16s", String.format("%.2f", pj.getPrice()));
                }
                System.out.println("\n");
                count = 0;
            } else {
                System.out.print("");
            }
        }
        System.out.println("[0] Back to Shopping Menu");

        System.out.println("===========================================================================");
    }

    public void modifyProduct(String productId) {
        List<String> products = new ArrayList<>();
        boolean found = false;

        // Step 1: Read all products from file
        try (BufferedReader br = new BufferedReader(new FileReader(PRODUCT_FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                products.add(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        Scanner scn = new Scanner(System.in);

        // Step 2: Find product to modify
        for (int i = 0; i < products.size(); i++) {
            String[] parts = products.get(i).split("\\|");
            if (parts[0].equalsIgnoreCase(productId)) {
                found = true;

                System.out.println("Modify...");
                System.out.println(
                        "1. Name     2. Price     3. Unit     4. OS     5. Storage     6. RAM     7. Battery     8. Colour");
                System.out.print("Choose an option (1-8): ");

                int option;
                try {
                    option = Integer.parseInt(scn.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("\u001B[31mInvalid option. Must be a number.\u001B[0m");
                    return;
                }

                String newValue = "";
                switch (option) {
                    case 1:
                        System.out.print("Enter new name: ");
                        newValue = scn.nextLine().trim();
                        if (newValue.isEmpty()) {
                            System.out.println("Product name cannot be empty.");
                            return;
                        }
                        break;

                    case 2:
                        double price = 0;
                        while (true) {
                            System.out.print("Enter new price (RM): ");
                            try {
                                price = Double.parseDouble(scn.nextLine().trim());
                                if (price > 0) {
                                    newValue = String.valueOf(price);
                                    break;
                                } else {
                                    System.out.println("Price must be greater than 0.");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input. Please enter a valid number.");
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Enter new quantity/unit: ");
                        newValue = scn.nextLine().trim();
                        break;

                    case 4:
                        String[] osOptions = { "iOS", "Android" };
                        while (true) {
                            System.out.println("Choose OS:");
                            for (int j = 0; j < osOptions.length; j++) {
                                System.out.println((j + 1) + ". " + osOptions[j]);
                            }
                            System.out.print("Enter choice (1-2): ");
                            String c = scn.nextLine().trim();
                            if (c.equals("1") || c.equals("2")) {
                                newValue = osOptions[Integer.parseInt(c) - 1];
                                break;
                            }
                            System.out.println("Invalid choice.");
                        }
                        break;

                    case 5:
                        String[] storageOptions = { "64", "128", "256", "512" };
                        while (true) {
                            System.out.println("Choose storage (GB):");
                            for (int j = 0; j < storageOptions.length; j++) {
                                System.out.println((j + 1) + ". " + storageOptions[j] + "GB");
                            }
                            System.out.print("Enter choice (1-" + storageOptions.length + "): ");
                            String c = scn.nextLine().trim();
                            try {
                                int idx = Integer.parseInt(c) - 1;
                                if (idx >= 0 && idx < storageOptions.length) {
                                    newValue = storageOptions[idx];
                                    break;
                                }
                            } catch (NumberFormatException ignored) {
                            }
                            System.out.println("Invalid choice.");
                        }
                        break;

                    case 6:
                        String[] ramOptions = { "2", "6", "8", "12", "16" };
                        while (true) {
                            System.out.println("Choose RAM (GB):");
                            for (int j = 0; j < ramOptions.length; j++) {
                                System.out.println((j + 1) + ". " + ramOptions[j] + "GB");
                            }
                            System.out.print("Enter choice (1-" + ramOptions.length + "): ");
                            String c = scn.nextLine().trim();
                            try {
                                int idx = Integer.parseInt(c) - 1;
                                if (idx >= 0 && idx < ramOptions.length) {
                                    newValue = ramOptions[idx];
                                    break;
                                }
                            } catch (NumberFormatException ignored) {
                            }
                            System.out.println("Invalid choice.");
                        }
                        break;

                    case 7:
                        String[] batteryOptions = { "2000", "3200", "3349", "4000", "4422", "4600", "5000", "6000" };
                        while (true) {
                            System.out.println("Choose battery capacity (mAh):");
                            for (int j = 0; j < batteryOptions.length; j++) {
                                System.out.println((j + 1) + ". " + batteryOptions[j] + "mAh");
                            }
                            System.out.println((batteryOptions.length + 1) + ". Other (type manually)");
                            System.out.print("Enter choice: ");
                            String c = scn.nextLine().trim();
                            try {
                                int idx = Integer.parseInt(c) - 1;
                                if (idx >= 0 && idx < batteryOptions.length) {
                                    newValue = batteryOptions[idx];
                                    break;
                                } else if (idx == batteryOptions.length) {
                                    System.out.print("Enter custom battery capacity: ");
                                    String custom = scn.nextLine().trim();
                                    if (custom.matches("\\d+")) {
                                        newValue = custom;
                                        break;
                                    }
                                }
                            } catch (NumberFormatException ignored) {
                            }
                            System.out.println("Invalid choice.");
                        }
                        break;

                    case 8:
                        String[] mainColors = { "Black", "White", "Blue", "Red", "Green", "Yellow", "Purple" };
                        while (true) {
                            System.out.println("Choose colour:");
                            for (int j = 0; j < mainColors.length; j++) {
                                System.out.println((j + 1) + ". " + mainColors[j]);
                            }
                            System.out.println((mainColors.length + 1) + ". Other (type manually)");
                            System.out.print("Enter choice: ");
                            String c = scn.nextLine().trim();
                            try {
                                int idx = Integer.parseInt(c);
                                if (idx >= 1 && idx <= mainColors.length) {
                                    newValue = mainColors[idx - 1];
                                    break;
                                } else if (idx == mainColors.length + 1) {
                                    System.out.print("Enter custom colour: ");
                                    newValue = scn.nextLine().trim();
                                    break;
                                }
                            } catch (NumberFormatException ignored) {
                            }
                            System.out.println("Invalid choice.");
                        }
                        break;

                    default:
                        System.out.println("\u001B[31mInvalid option.\u001B[0m");
                        return;
                }

                // Step 3: Replace only the selected field
                parts[option] = newValue; // option matches index in array (1 = name, etc.)
                products.set(i, String.join("|", parts));

                break;
            }
        }

        if (!found) {
            System.out.println("Product not found.");
            return;
        }

        // Step 4: Save changes back to file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(PRODUCT_FILE_PATH))) {
            for (String product : products) {
                bw.write(product);
                bw.newLine();
            }
            System.out.println("✅ Product updated successfully.");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }

    public void deleteProduct(String productId) {
        List<String> products = new ArrayList<>();

        // Read all products into memory
        try (BufferedReader br = new BufferedReader(new FileReader(PRODUCT_FILE_PATH))) {
            String line;
            boolean found = false;
            while ((line = br.readLine()) != null) {
                if (line.startsWith(productId + "|")) {
                    found = true; // product to delete found
                } else {
                    products.add(line); // keep product
                }
            }

            if (!found) {
                System.out.println("Product ID not found: " + productId);
                return;
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        // Write updated list back to file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(PRODUCT_FILE_PATH))) {
            for (String product : products) {
                bw.write(product);
                bw.newLine();
            }
            System.out.println("✅ Product deleted successfully: " + productId);
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }

    public void cls() {
        try {
            if (System.getProperty("os.name").toLowerCase().contains("win")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Error clearing screen: " + e.getMessage());
        }
    }
}
