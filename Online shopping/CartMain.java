import java.io.*;
import java.util.*;

public class CartMain {
    private final String CART_FILE_PATH = "cart.txt";
    private final String CUSTOMER_FILE_PATH = "customer.txt";

    Scanner scn = new Scanner(System.in);

    Session session = new Session();
    String currentUser = session.getUser();
    String userId = getUserIdByName(currentUser);

    int productIndex = 0;
    String productId;
    String productName;

    public void viewCart() throws InterruptedException {
        cls();

        List<CartItem> cartItems = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(CART_FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data.length == 3 && data[0].equals(userId)) {
                    String productId = data[1];
                    int quantity = Integer.parseInt(data[2]);
                    cartItems.add(new CartItem(productId, quantity));
                }
            }
        } catch (IOException e) {
            System.out.println("\u001B[31mError reading cart file: " + e.getMessage() + "\u001B[0m");
        }

        if (cartItems.isEmpty()) {
            System.out.println("\u001B[33mYour cart is empty.\u001B[0m");
        } else {
            System.out.println("Your Cart:");
            // Load all products into a map for quick lookup
            Map<String, String[]> productIdToInfo = new HashMap<>();
            try (BufferedReader prodReader = new BufferedReader(new FileReader("product.txt"))) {
                String prodLine;
                while ((prodLine = prodReader.readLine()) != null) {
                    String[] prodData = prodLine.split("\\|");
                    if (prodData.length >= 3) {
                        // prodData[0]=ID, prodData[1]=Name, prodData[2]=Price
                        productIdToInfo.put(prodData[0], new String[] { prodData[1], prodData[2] });
                    }
                }
            } catch (IOException e) {
                System.out.println("\u001B[31mError reading product file: " + e.getMessage() + "\u001B[0m");
            }

            double total = 0.0;
            int productCount = 0;
            System.out.printf("No. %-25s %-12s %-8s %-12s%n", "Product", "Unit Price", "Amount", "Item Subtotal");
            System.out.println("---------------------------------------------------------------------");
            for (CartItem item : cartItems) {
                String productId = item.getProductId();
                String quantity = String.valueOf(item.getQuantity());
                String[] info = productIdToInfo.getOrDefault(productId, new String[] { "Unknown Product", "0.00" });
                String productName = info[0];
                String price = info[1];

                // Check stock from product.txt (unit is at index 3)
                String unit = "0";
                try (BufferedReader prodReader = new BufferedReader(new FileReader("product.txt"))) {
                    String prodLine;
                    while ((prodLine = prodReader.readLine()) != null) {
                        String[] prodData = prodLine.split("\\|");
                        if (prodData.length >= 4 && prodData[0].equals(productId)) {
                            unit = prodData[3];
                            break;
                        }
                    }
                } catch (IOException e) {

                }

                double itemTotal = Double.parseDouble(price) * Integer.parseInt(quantity);
                total += itemTotal;

                productCount++;

                String stockStatus = unit.equals("0") ? " (Out Of Stock)" : "";
                System.out.printf("%d.  %-25s RM%-10s %-8s RM%-10.2f%s%n", productCount, productName, price, quantity,
                        itemTotal, stockStatus);
            }

            System.out.println("---------------------------------------------------------------------");
            System.out.printf("Total Price: RM %.2f\n\n", total);

            System.out.println("1. Modify quantity");
            System.out.println("2. Remove item");
            System.out.println("3. Checkout");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = scn.nextInt();
            scn.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    productIndex = 0;
                    System.out.printf("Enter product number to modify quantity (1~%d): ", productCount);
                    productIndex = scn.nextInt();

                    if (productIndex < 1 || productIndex > productCount) {
                        System.out.println("\u001B[31mInvalid product number.\u001B[0m");
                        return;
                    }

                    productId = cartItems.get(productIndex - 1).getProductId();
                    productName = getProductNameById(productId);
                    System.out.println(
                            "\u001B[32mYou selected product: " + productId + " - " + productName + "\u001B[0m");

                    System.out.print("Enter new quantity: ");
                    int newQuantity = scn.nextInt();
                    if (newQuantity < 0) {
                        System.out.println("\u001B[31mInvalid quantity. It must be greater than 0.\u001B[0m");
                        return;
                    } else if (newQuantity == 0) {
                        System.out.print("Are you sure you want to remove " + productName + " from the cart? (Y/N): ");
                        String confirm = scn.next();
                        if (!confirm.equalsIgnoreCase("Y")) {
                            System.out.println("\u001B[33mItem not removed from cart.\u001B[0m");
                            return;
                        }
                        System.out.println("\u001B[32mRemoving " + productName + " from the cart.\u001B[0m");
                        Thread.sleep(1000);
                        removeFromCart(productId);
                    } else {
                        modifyQuantityInCart(productId, newQuantity);
                    }
                    viewCart(); // Refresh cart view
                    break;
                case 2:
                    productIndex = 0;
                    System.out.printf("Enter product number to remove (1~%d): ", productCount);
                    productIndex = scn.nextInt();

                    if (productIndex < 1 || productIndex > productCount) {
                        System.out.println("\u001B[31mInvalid product number.\u001B[0m");
                        return;
                    }

                    productId = cartItems.get(productIndex - 1).getProductId();
                    productName = getProductNameById(productId);
                    System.out.println(
                            "\u001B[32mYou selected product: " + productId + " - " + productName + "\u001B[0m");
                    removeFromCart(productId);
                    break;
                case 3:
                    System.out.println("\nPayment methods: ");
                    System.out.println("1. Cash on delivery");
                    System.out.println("2. TnG eWallet");
                    System.out.println("3. Credit/Debit Card");
                    System.out.println("4. Back to cart");
                    System.out.print("Choose payment method (1-4): ");
                    int paymentChoice = scn.nextInt();
                    scn.nextLine(); // Consume newline
                    if (paymentChoice < 1 || paymentChoice > 4) {
                        System.out.println("\u001B[31mInvalid payment method. Please try again.\u001B[0m");
                        return;
                    }
                    String paymentMethod = "";
                    switch (paymentChoice) {
                        case 1:
                            paymentMethod = "Cash on delivery";
                            break;
                        case 2:
                            paymentMethod = "TnG eWallet";
                            break;
                        case 3:
                            paymentMethod = "Credit/Debit Card";
                            break;
                        case 4:
                            System.out.println("Returning to cart.");
                            return;
                    }
                    System.out.println("\u001B[32mYou selected payment method: " + paymentMethod + "\u001B[0m");
                    System.out.println("\u001B[32mProcessing your order...\u001B[0m");
                    clearCart(); // Clear the cart after checkout
                    Thread.sleep(1000);
                    OrderMain order = new OrderMain();
                    order.orderMain(userId, paymentMethod, cartItems);
                    break;
                case 4:
                    System.out.println("Exiting cart view.");
                    break;
                default:
                    System.out.println("\u001B[31mInvalid option.\u001B[0m");
            }
            Thread.sleep(250);
            viewCart();
        }
    }

    public void modifyQuantityInCart(String productId, int newQuantity) throws InterruptedException {
        try {
            File cartFile = new File(CART_FILE_PATH);
            if (!cartFile.exists()) {
                System.out.println("\u001B[33mCart is empty.\u001B[0m");
                return;
            }

            String fileName = "product.txt";
            boolean found = false;

            try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] data = line.split("\\|");

                    if (data.length >= 4 && data[0].equalsIgnoreCase(productId)) {
                        found = true;
                        int stock = Integer.parseInt(data[3]); // index 3 = quantity in file

                        if (stock >= newQuantity) {
                            System.out.println("Enough stock available: " + stock + " units in stock.");
                        } else {
                            System.out.println("Not enough stock. Available: " + stock + " units.");
                            scn.nextLine();
                            System.out.print("Enter to continue...");
                            scn.nextLine();
                            viewCart();
                        }
                        break; // stop searching
                    }
                }
            } catch (IOException e) {
                System.out.println("Error reading file: " + e.getMessage());
            }

            if (!found) {
                System.out.println("Product ID not found: " + productId);
            }

            List<String> updatedLines = new ArrayList<>();
            boolean itemFound = false;

            try (BufferedReader reader = new BufferedReader(new FileReader(cartFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split("\\|");

                    if (parts.length == 3) {
                        String existingUserId = parts[0];
                        String existingProductId = parts[1];

                        if (existingUserId.equals(userId) && existingProductId.equals(productId)) {
                            line = userId + "|" + productId + "|" + newQuantity; // Update quantity
                            itemFound = true;
                        }
                    }

                    updatedLines.add(line); // Keep other lines
                }
            }

            if (!itemFound) {
                System.out.println("\u001B[33mProduct ID " + productId + " not found in cart.\u001B[0m");
                return;
            }

            // Write updated lines back to the file
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(cartFile))) {
                for (String l : updatedLines) {
                    writer.write(l);
                    writer.newLine();
                }
            }

            System.out.println(
                    "\u001B[32mProduct ID " + productId + " quantity updated to " + newQuantity + ".\u001B[0m");

        } catch (IOException e) {
            System.out.println("\u001B[31mError modifying item in cart: " + e.getMessage() + "\u001B[0m");
        }
    }

    public void addToCart(String productId) {
        try {
            // Create cart.txt if it doesn't exist
            File cartFile = new File(CART_FILE_PATH);
            if (!cartFile.exists()) {
                cartFile.createNewFile();
            }

            List<String> updatedLines = new ArrayList<>();
            boolean itemFound = false;

            // Read and update lines
            try (BufferedReader reader = new BufferedReader(new FileReader(cartFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split("\\|");

                    if (parts.length == 3) {
                        String existingUserId = parts[0];
                        String existingProductId = parts[1];
                        int quantity = Integer.parseInt(parts[2]);

                        if (existingUserId.equals(userId) && existingProductId.equals(productId)) {
                            quantity++; // Increase quantity
                            line = userId + "|" + productId + "|" + quantity;
                            itemFound = true;
                        }
                    }

                    updatedLines.add(line);
                }
            }

            // If not found, add new item
            if (!itemFound) {
                updatedLines.add(userId + "|" + productId + "|" + "1");
            }

            // Write all lines back
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(cartFile))) {
                for (String l : updatedLines) {
                    writer.write(l);
                    writer.newLine();
                }
            }

            System.out.println("\u001B[32mProduct ID " + productId + " added to cart successfully for user " + userId
                    + ".\u001B[0m");

        } catch (IOException e) {
            System.out.println("\u001B[31mError adding item to cart: " + e.getMessage() + "\u001B[0m");
        }
    }

    public void removeFromCart(String productId) {
        try {
            File cartFile = new File(CART_FILE_PATH);
            if (!cartFile.exists()) {
                System.out.println("\u001B[33mCart is empty.\u001B[0m");
                return;
            }

            List<String> updatedLines = new ArrayList<>();
            boolean itemFound = false;

            try (BufferedReader reader = new BufferedReader(new FileReader(cartFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split("\\|");

                    if (parts.length == 3) {
                        String existingUserId = parts[0];
                        String existingProductId = parts[1];

                        if (existingUserId.equals(userId) && existingProductId.equals(productId)) {
                            itemFound = true; // Found the item to remove
                            continue; // Skip this line
                        }
                    }

                    updatedLines.add(line); // Keep other lines
                }
            }

            if (!itemFound) {
                System.out.println("\u001B[33mProduct ID " + productId + " not found in cart.\u001B[0m");
                return;
            }

            // Write updated lines back to the file
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(cartFile))) {
                for (String l : updatedLines) {
                    writer.write(l);
                    writer.newLine();
                }
            }

            System.out.println("\u001B[32mProduct ID " + productId + " removed from cart successfully.\u001B[0m");

        } catch (IOException e) {
            System.out.println("\u001B[31mError removing item from cart: " + e.getMessage() + "\u001B[0m");
        }
    }

    public void clearCart() {
        try {
            File cartFile = new File(CART_FILE_PATH);
            if (!cartFile.exists()) {
                System.out.println("\u001B[33mCart is already empty.\u001B[0m");
                return;
            }

            List<String> updatedLines = new ArrayList<>();
            boolean hasItems = false;

            try (BufferedReader reader = new BufferedReader(new FileReader(cartFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split("\\|");

                    if (parts.length == 3) {
                        String existingUserId = parts[0];

                        // Keep lines for other users
                        if (!existingUserId.equals(userId)) {
                            updatedLines.add(line);
                        } else {
                            hasItems = true; // Found an item for this user
                        }
                    } else {
                        updatedLines.add(line); // Keep malformed or other lines
                    }
                }
            }

            if (!hasItems) {
                System.out.println("\u001B[33mNo items found in your cart.\u001B[0m");
                return;
            }

            // Write back only the remaining lines
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(cartFile))) {
                for (String l : updatedLines) {
                    writer.write(l);
                    writer.newLine();
                }
            }

            // System.out.println("\u001B[32mYour cart has been cleared
            // successfully.\u001B[0m");

        } catch (IOException e) {
            System.out.println("\u001B[31mError clearing cart: " + e.getMessage() + "\u001B[0m");
        }
    }

    private String getUserIdByName(String username) {
        String userId = "Guest"; // Default if user not found

        try (BufferedReader reader = new BufferedReader(new FileReader(CUSTOMER_FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|");

                // Check if the array has at least 2 elements and the name matches
                if (data.length >= 2 && username.equalsIgnoreCase(data[1])) {
                    userId = data[0]; // First element is the user ID (CU001, etc.)
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("\u001B[31mError reading customer file: " + e.getMessage() + "\u001B[0m");
        }

        return userId;
    }

    public String getProductNameById(String productId) {
        try (BufferedReader reader = new BufferedReader(new FileReader("product.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 2 && parts[0].equals(productId)) {
                    return parts[1]; // product name
                }
            }
        } catch (IOException e) {
            System.out.println("\u001B[31mError reading product file: " + e.getMessage() + "\u001B[0m");
        }
        return "Unknown Product";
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
