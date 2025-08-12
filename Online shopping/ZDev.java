import java.util.Scanner;
// ================================
// |>>>>Attention Developers!<<<<<|
// ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
// This is a developer mode class to test various functionalities,
// and access different parts of the application.

// It is not part of the main application flow and is used for development purposes only.
// It allows the developer to quickly navigate through the code in every class
// without needing to run the entire application each time.

// Created by Yong Kai Quan on 2025-8-2, 5:14AM

// Remember to remove this class before deploying the application to production!!!
// To activate developer mode, run this class directly or enter 666 in ShoppingMenu.java.

public class ZDev {
    public static void main(String[] args) {
        String name = "Kai Quan DEV";
        Session session = new Session();
        session.clearSession();
        session.setUser(name);
        System.out.println("======================================");
        System.out.println("|                                    |");
        System.out.println("|            Developer Mode          |");
        System.out.println("|                                    |");
        System.out.println("======================================");
        System.out.println("By " + name);

        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("\nSelect a class to access:");
            System.out.println("1. Login");
            System.out.println("2. ShoppingMenu");
            System.out.println("3. StaffMain");
            System.out.println("4. ViewProduct");
            System.out.println("5. AddProduct");
            System.out.println("6. ViewCustomer");
            System.out.println("7. ViewEmployee");
            System.out.println("8. Product main");
            System.out.println("9. Cart");
            System.out.println("10. View Cart");
            System.out.println("11. CartMain");
            System.out.println("12. View Order");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            try {
                switch (choice) {
                    case 1:
                        Login login = new Login();
                        login.login();
                        break;
                    case 2:
                        AShoppingMenu menu = new AShoppingMenu();
                        menu.shoppingMenu();
                        break;
                    case 3:
                        StaffMain staffMain = new StaffMain();
                        staffMain.staffMain();
                        break;
                    case 4:
                        ViewProduct viewProduct = new ViewProduct();
                        viewProduct.viewProduct();
                        break;
                    case 5:
                        AddProduct addProduct = new AddProduct();
                        addProduct.addProduct();
                        break;
                    case 6:
                        ViewCustomer viewCustomer = new ViewCustomer();
                        viewCustomer.viewCustomer();
                        break;
                    case 7:
                        ViewEmployee viewEmployee = new ViewEmployee();
                        viewEmployee.viewEmployee();
                        break;
                    case 8:
                        ProductMain productMain = new ProductMain();
                        System.out.println("Select a brand:");
                        System.out.println("1. Oppo");
                        System.out.println("2. iPhone");
                        System.out.println("3. Samsung");
                        System.out.print("Enter your choice (1-3): ");
                        int option = scanner.nextInt();
                        if (option == 1) {
                            productMain.productMain(1); // Oppo
                        } else if (option == 2) {
                            productMain.productMain(2); // iPhone
                        } else if (option == 3) {
                            productMain.productMain(3); // Samsung
                        }
                        productMain.productMain(option);
                        break;
                    case 9:
                        CartMain cart = new CartMain();
                        cart.viewCart();
                        break;
                    case 10:
                        CartMain viewCart = new CartMain();
                        viewCart.viewCart();
                        break;
                    case 11:
                        CartMain cartMain = new CartMain();
                        cartMain.viewCart();
                        break;
                    case 12:
                        OrderMain orderMain = new OrderMain();
                        orderMain.viewOrder(name);
                        break;
                    case 0:
                        exit = true;
                        System.out.println("Exiting developer mode.");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }
}
