import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class OrderMain {
    private static final String ORDER_FILE = "order.txt";

    private List<CartItem> cartItems;
    Order order = new Order();

    // Constructor to receive all needed data
    public void orderMain(String userId, String paymentMethod, List<CartItem> cartItems) {
        order.setUserId(userId);
        order.setPaymentMethod(paymentMethod);
        this.cartItems = cartItems;
        saveOrders();
    }

    public void updateOrderStatus(String orderId, String newStatus) throws InterruptedException {
        List<String> fileContent = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(ORDER_FILE))) {
            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts[0].equals(orderId)) { // Found matching order ID
                    parts[4] = newStatus; // Status is at index 4
                    found = true;
                    System.out.println("Order " + orderId + " status changed to: " + newStatus);
                    Thread.sleep(500);
                }
                fileContent.add(String.join("|", parts));
            }

            if (!found) {
                System.out.println("\u001B[31mOrder ID not found.\u001B[0m");
                Thread.sleep(500);
            }

        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        // Write the updated content back to the file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ORDER_FILE))) {
            for (String line : fileContent) {
                bw.write(line);
                bw.newLine();
            }
            //System.out.println("File updated successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
        StaffMain staffMain = new StaffMain();
        staffMain.manageOrderStatus();
    }

    // Method to view orders
    public void viewOrder(String userId) throws InterruptedException {
        // Get user address from customer.txt
        cls();
        String userAddress = getUserAddress(userId);

        try (BufferedReader orderReader = new BufferedReader(new FileReader(ORDER_FILE))) {
            String line;
            boolean found = false;

            System.out.println("==================================================");
            System.out.println("                   ORDER SUMMARY                  ");
            System.out.println("==================================================");
            System.out.println("Customer ID : " + userId);
            System.out.println("Address     : " + userAddress);
            System.out.println("--------------------------------------------------");
            System.out.printf("%-25s %-10s %-10s %-12s %-10s%n",
                    "Product Name", "Price", "Quantity", "Total Price", "Status");
            System.out.println("--------------------------------------------------");

            while ((line = orderReader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 7 && parts[1].equals(userId)) {
                    String productId = parts[2];
                    int quantity = Integer.parseInt(parts[6]);
                    String status = parts[4];

                    // Get product name & price
                    String[] productInfo = getProductInfo(productId);
                    String productName = productInfo[0];
                    double price = Double.parseDouble(productInfo[1]);

                    double totalPrice = price * quantity;

                    System.out.printf("%-25s %-10.2f %-10d %-12.2f %-10s%n",
                            productName, price, quantity, totalPrice, status);

                    found = true;
                }
            }

            if (!found) {
                System.out.println("No orders found for this customer.");
            }

            System.out.println("==================================================");

        } catch (IOException e) {
            System.out.println("Error reading order file: " + e.getMessage());
        }
        System.out.println("*Product will be arrived within 4 to 5 days in local country only.");
        System.out.print("Press Enter to continue...");
        Scanner scn = new Scanner(System.in);
        scn.nextLine();
        AShoppingMenu menu = new AShoppingMenu();
        menu.shoppingMenu();
    }

    // Get user address from customer.txt
    private String getUserAddress(String userId) {
        try (BufferedReader reader = new BufferedReader(new FileReader("customer.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 6 && parts[0].equals(userId)) {
                    return parts[5]; // Address column
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading customer file: " + e.getMessage());
        }
        return "Address not found";
    }

    // Get product name & price from product.txt
    private String[] getProductInfo(String productId) {
        try (BufferedReader reader = new BufferedReader(new FileReader("product.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 3 && parts[0].equals(productId)) {
                    return new String[] { parts[1], parts[2] }; // Name, Price
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading product file: " + e.getMessage());
        }
        return new String[] { "Unknown Product", "0" };
    }

    // Save each cart item as a separate order
    private void saveOrders() {
        String orderDate = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        String status = "Pending";

        for (CartItem item : cartItems) {
            String orderId = generateOrderId();
            saveOrder(orderId, order.getUserId(), item.getProductId(), orderDate, status, order.getPaymentMethod(),
                    item.getQuantity());
            modifyProductQuantity(item.getProductId(), item.getQuantity());
        }

        System.out.println("Orders saved successfully.");
    }

    private void saveOrder(String orderId, String userId, String productId, String orderDate, String status,
            String paymentMethod, int quantity) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ORDER_FILE, true))) {
            String line = String.join("|", orderId, userId, productId, orderDate, status, paymentMethod,
                    String.valueOf(quantity));
            writer.write(line);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error saving order: " + e.getMessage());
        }
    }

    private void modifyProductQuantity(String productId, int quantity) { // Modify product quantity after order
        List<String> updatedLines = new ArrayList<>();
        boolean found = false;

        try (BufferedReader reader = new BufferedReader(new FileReader("product.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 4 && parts[0].equals(productId)) {
                    int stock = Integer.parseInt(parts[3]) - quantity; // Update stock
                    parts[3] = String.valueOf(stock);
                    found = true;
                }
                updatedLines.add(String.join("|", parts));
            }
        } catch (IOException e) {
            System.out.println("Error reading product file: " + e.getMessage());
        }

        if (found) { // If product ID was found, write updated lines back to file
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("product.txt"))) {
                for (String updatedLine : updatedLines) {
                    writer.write(updatedLine);
                    writer.newLine();
                }
            } catch (IOException e) {
                System.out.println("Error writing product file: " + e.getMessage());
            }
        } else {
            System.out.println("Product ID not found: " + productId);
        }

    }

    private String generateOrderId() {
        int maxId = 0;
        File file = new File(ORDER_FILE);

        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split("\\|");
                    if (parts.length > 0 && parts[0].startsWith("OD")) {
                        try {
                            int num = Integer.parseInt(parts[0].substring(2));
                            if (num > maxId) {
                                maxId = num;
                            }
                        } catch (NumberFormatException ignored) {
                        }
                    }
                }
            } catch (IOException e) {
                System.out.println("Error reading order file: " + e.getMessage());
            }
        }

        return String.format("OD%03d", maxId + 1);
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
