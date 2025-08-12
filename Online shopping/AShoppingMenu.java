import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class AShoppingMenu {
    
    public static void main(String[] args) throws InterruptedException {
        AShoppingMenu menu = new AShoppingMenu();
        Session session = new Session();
        session.clearSession();
        menu.shoppingMenu();
    }

    /**
     * @throws InterruptedException
     */
    public void shoppingMenu() throws InterruptedException {
        cls();
        Login login = new Login();
        Scanner scn = new Scanner(System.in);
        Session session = new Session();

        System.out.println("======================================");
        System.out.println("||                                   ||");
        System.out.println("||          Online Shopping          ||");
        System.out.println("||                                   ||");
        System.out.println("======================================");
        System.out.println("Welcome, " + session.getUser() + "!");
        System.out.println("Please select a brand:");
        System.out.println("1. Oppo");
        System.out.println("2. iPhone");
        System.out.println("3. Samsung");
        System.out.println("4. Cart");
        System.out.println("5. Order History");
        System.out.println("6. Exit");

        if (session.getUser().equals("Guest")) {
            System.out.println("\n7. Login");
        } else {
            System.out.println("\n7. Logout");
        }

        System.out.print("Option (1~7): ");

        int option;
        try {
            option = scn.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("\n\u001B[31mInvalid input, try again!\u001B[0m");
            Thread.sleep(900);
            scn.nextLine(); // Clear the scanner buffer
            shoppingMenu(); // Loop back
            return;
        }

        switch (option) {
            case 1:
            case 2:
            case 3:
                ProductMain productMain = new ProductMain();
                productMain.productMain(option);
                break;

            case 4:
                System.out.println("View Cart");
                if (session.getUser().equals("Guest")) {
                    System.out.println("\n\u001B[31mYou need to login first!\u001B[0m");
                    Thread.sleep(900);
                    break;
                }
                new CartMain().viewCart();
                Thread.sleep(750);
                break;

            case 5:
                System.out.println("View Your Order");
                if (session.getUser().equals("Guest")) {
                    System.out.println("\n\u001B[31mYou need to login first!\u001B[0m");
                    Thread.sleep(900);
                    break;
                }
                OrderMain orderMain = new OrderMain();
                orderMain.viewOrder(getUserIdByName(session.getUser()));
                Thread.sleep(750);
                break;

            case 6:
                cls();
                session.clearSession(); // delete session.txt
                System.out.println("\nThank you and please come again!\n\n");
                System.exit(0); // exit the program
                break;

            case 7:// Staff
                if (session.getUser().equals("Guest")) {
                    login.login();
                } else {
                    System.out.printf("\nAre you sure want to logout? (%s)\n", session.getUser());
                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.print("> ");
                    if (scn.nextInt() == 1) {
                        System.out.println("Logging out...");
                        session.clearSession();
                        Thread.sleep(700);
                    }
                }
                break;

            case 666: // Developer mode
                ZDev.main(null);
                System.out.println("\n\u001B[32mDeveloper mode activated.\u001B[0m");
                Thread.sleep(500);
                break;
            default:
                System.out.println("\n\u001B[31mNo such option, try again!\u001B[0m");
                Thread.sleep(900);
                shoppingMenu(); // Loop back
                break;
        }
        shoppingMenu();
    }

    private String getUserIdByName(String username) {
        String userId = "Guest"; // Default if user not found
        String CUSTOMER_FILE_PATH = "customer.txt"; // Path to customer file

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

    // Clear screen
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
