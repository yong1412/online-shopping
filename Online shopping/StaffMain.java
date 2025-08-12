import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StaffMain {

    Scanner scn = new Scanner(System.in);

    ViewProduct viewProduct = new ViewProduct();
    ProductMain product = new ProductMain();

    String productId = "";
    boolean validId = false;

    public void staffMain() throws InterruptedException {
        List<Employee> employeeList = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("employee.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data.length == 9) {
                    Employee e = new Employee(
                            data[0], data[1], data[2], data[3], data[4],
                            data[5], data[6], data[7], data[8]);
                    employeeList.add(e);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading employee file: " + e.getMessage());
        }

        Session session = new Session();
        cls();
        System.out.println("======================================");
        System.out.println("|                                    |");
        System.out.println("|                Staff               |");
        for (Employee e : employeeList) {
            if (e.getName().equals(session.getUser()) && e.getPosition().equals("FT")) {
                System.out.println("|             (Full Time)            |");
            } else if (e.getName().equals(session.getUser()) && e.getPosition().equals("PT")) {
                System.out.println("|             (Part Time)            |");
            } else if (e.getName().equals(session.getUser()) && e.getPosition().equals("DV")) {
                System.out.println("|             (Developer)            |");
            } else if (e.getName().equals(session.getUser()) && e.getPosition().equals("AD")) {
                System.out.println("|               (Admin)              |");
            }
        }
        System.out.println("======================================");
        System.out.println("Welcome, " + session.getUser());
        System.out.println("Product Management: ");
        System.out.println("1. Order Management");
        System.out.println("2. View Products");
        System.out.println("3. View Customers");
        for (Employee e : employeeList) { // Check employee position
            if (e.getName().equals(session.getUser()) && e.getPosition().equals("FT")) {
                System.out.println("4. Add Product");
                System.out.println("5. Update Product Details");
                System.out.println("6. Delete Product");
                break;
            } else if (e.getName().equals(session.getUser()) && e.getPosition().equals("AD")) {
                System.out.println("4. Add Product");
                System.out.println("5. Update Product Details");
                System.out.println("6. Delete Product");
                System.out.println("7. Staff Management");
                break;
            } else if (e.getName().equals(session.getUser()) && e.getPosition().equals("DV")) {
                System.out.println("4. Add Product");
                System.out.println("5. Update Product Details");
                System.out.println("6. Delete Product");
                System.out.println("7. Staff Management");
                System.out.println("8. Developer Mode");
                break;
            }
        }
        System.out.println("0. Logout");
        System.out.print("Option: ");

        int option = scn.nextInt();
        scn.nextLine(); // Consume newline

        for (Employee e : employeeList) {
            if (e.getName().equals(session.getUser()) && e.getPosition().equals("PT")) {
                if (option >= 4 && option <= 8) {
                    System.out.println("Invalid option.");
                    Thread.sleep(700);
                    staffMain();
                    return;
                }
            } else if (e.getName().equals(session.getUser()) && e.getPosition().equals("FT")) {
                if (option == 7 || option == 8) {
                    System.out.println("Invalid option.");
                    Thread.sleep(700);
                    staffMain();
                    return;
                }
            } else if (e.getName().equals(session.getUser()) && e.getPosition().equals("AD")) {
                if (option == 8) {
                    System.out.println("Invalid option.");
                    Thread.sleep(700);
                    staffMain();
                    return;
                }
            }
        }

        switch (option) {
            case 1: // Order Management
                manageOrderStatus();
                break;
            case 2:
                viewProduct.viewProduct();
                System.out.print("Enter to continue...");
                scn.nextLine();
                cls();
                staffMain();
                break;
            case 3:
                viewCustomer();
                cls();
                staffMain();
                break;
            case 4:
                AddProduct addProduct = new AddProduct();
                addProduct.addProduct();
                break;
            case 5:
                productId = "";
                validId = false;
                do {
                    viewProduct.viewProduct();
                    System.out.print("Enter product ID to modify (Enter N to exit): ");
                    productId = scn.nextLine();
                    if (productId.isEmpty()) {
                        System.out.println("\u001B[31mProduct ID cannot be empty.\u001B[0m");
                        Thread.sleep(500);
                    } else if (productId.equalsIgnoreCase("N")) {
                        System.out.println("Exiting product modification.");
                        staffMain();
                        return;
                    } else if (!productId.startsWith("O") && !productId.startsWith("I") && !productId.startsWith("S")) {
                        System.out.println("\u001B[31mInvalid product ID format.\u001B[0m");
                        Thread.sleep(500);
                    } else {
                        validId = true;
                    }

                } while (!validId);
                product.modifyProduct(productId);
                break;
            case 6:
                productId = "";
                validId = false;
                do {
                    viewProduct.viewProduct();
                    System.out.print("Enter product ID to delete (Enter N to exit): ");
                    productId = scn.nextLine();
                    if (productId.isEmpty()) {
                        System.out.println("\u001B[31mProduct ID cannot be empty.\u001B[0m");
                        Thread.sleep(500);
                    } else if (productId.equalsIgnoreCase("N")) {
                        System.out.println("Exiting product deletion.");
                        staffMain();
                        return;
                    } else if (!productId.startsWith("O") && !productId.startsWith("I") && !productId.startsWith("S")) {
                        System.out.println("\u001B[31mInvalid product ID format.\u001B[0m");
                        Thread.sleep(500);
                    } else {
                        validId = true;
                    }

                } while (!validId);
                product.deleteProduct(productId);
                break;
            case 7:
                boolean exit = false;
                do {
                    ViewEmployee viewEmployee = new ViewEmployee();
                    viewEmployee.viewEmployee();
                    System.out.println("\n1. Modify staff");
                    System.out.println("2. Add staff");
                    System.out.println("3. Back");
                    System.out.print("Select an option: ");
                    int staffOption = scn.nextInt();
                    scn.nextLine(); // Consume newline
                    switch (staffOption) {
                        case 1:
                            employeeManagement();
                            break;
                        case 2:
                            AddStaff addStaff = new AddStaff();
                            addStaff.addStaff();
                            break;
                        case 3:
                            System.out.println("Returning to staff main menu.");
                            exit = true;
                            break;
                        default:
                            System.out.println("\u001B[31mInvalid option.\u001B[0m");
                            Thread.sleep(500);
                            break;
                    }
                } while (!exit); // Loop until user decides to exit
                staffMain();
                break;
            case 8:
                System.out.println("Developer Mode");
                ZDev.main(null);
                break;
            case 0:
                System.out.printf("\nAre you sure want to logout? (%s)\n", session.getUser());
                System.out.println("1. Yes");
                System.out.println("2. No");
                System.out.print("> ");
                if (scn.nextInt() == 1) {
                    System.out.println("Logging out...");
                    session.clearSession();
                    AShoppingMenu shoppingMain = new AShoppingMenu();
                    shoppingMain.shoppingMenu();
                    Thread.sleep(700);
                }
                staffMain();
                break;
            default:
                System.out.println("Invalid option. Please try again.");
                Thread.sleep(700);
                staffMain();
                break;
        }
    }

    public void manageOrderStatus() throws InterruptedException {
        String orderId = "";
        String status = "";
        do {
            cls();
            viewAllOrders();
            System.out.print("\nSearch Order ID (Enter N to exit): ");
            orderId = scn.nextLine();
            if (orderId.isEmpty()) {
                System.out.println("\u001B[31mOrder ID cannot be empty.\u001B[0m");
                Thread.sleep(500);
            } else if (orderId.equalsIgnoreCase("N")) {
                System.out.println("Exiting order management.");
                staffMain();
                return;
            } else {
                System.out.println("Updating order status: ");
                System.out.println("1. Pending");
                System.out.println("2. Processing");
                System.out.println("3. Completed");
                System.out.println("4. Cancelled");
                System.out.print("Select order status to update: ");
                int statusOption = scn.nextInt();
                if (statusOption < 1 || statusOption > 4) {
                    System.out.println("\u001B[31mInvalid option.\u001B[0m");
                    Thread.sleep(500);
                    break;
                }
                switch (statusOption) {
                    case 1:
                        status = "Pending";
                        break;
                    case 2:
                        status = "Processing";
                        break;
                    case 3:
                        status = "Completed";
                        break;
                    case 4:
                        status = "Cancelled";
                        break;
                }
            }
        } while (orderId.isEmpty() || status.isEmpty());
        OrderMain orderMain = new OrderMain();
        orderMain.updateOrderStatus(orderId, status);
    }

    public void viewAllOrders() {
        File orderFile = new File("order.txt");

        if (!orderFile.exists()) {
            System.out.println("\u001B[33mNo orders found.\u001B[0m");
            return;
        }

        System.out.println("\n==================== All Orders ====================");
        System.out.printf("%-8s %-8s %-8s %-12s %-12s %-15s %-8s\n",
                "OrderID", "CustID", "ProdID", "Date", "Status", "Payment", "Qty");
        System.out.println("-----------------------------------------------------");

        try (BufferedReader br = new BufferedReader(new FileReader(orderFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 7) {
                    System.out.printf("%-8s %-8s %-8s %-12s %-12s %-15s %-8s\n",
                            parts[0], parts[1], parts[2], parts[3], parts[4], parts[5], parts[6]);
                }
            }
        } catch (IOException e) {
            System.out.println("\u001B[31mError reading orders: " + e.getMessage() + "\u001B[0m");
        }
    }

    public void employeeManagement() throws InterruptedException {
        ViewEmployee viewEmployee = new ViewEmployee();
        EmployeeMain employeeMain = new EmployeeMain();

        do {
            cls();
            viewEmployee.viewEmployee();
            System.out.print("\nEnter Employee ID to edit details (Enter N to exit): ");
            String employeeId = scn.nextLine();
            if (employeeId.isEmpty()) {
                System.out.println("\u001B[31mEmployee ID cannot be empty.\u001B[0m");
                continue;
            } else if (employeeId.equalsIgnoreCase("N")) {
                System.out.println("Exiting employee management.");
                return;
            }

            System.out.println("\n1. Update Employee Details");
            System.out.println("2. Change Employee Salary");
            System.out.println("3. Remove/Fire Employee");
            System.out.println("4. Exit");
            System.out.print("Select an option: ");
            int option = scn.nextInt();
            scn.nextLine(); // Consume newline
            switch (option) {
                case 1: // Update Employee Details
                    employeeMain.updateEmployee(employeeId);
                    break;
                case 2: // Change Employee Salary
                    employeeMain.changeSalary(employeeId);
                    break;
                case 3: // Remove/Fire Employee
                    System.out.printf("Are you sure you want to delete employee %s? (1 = Yes, 2 = No): ", employeeId);
                    int confirm = scn.nextInt();
                    scn.nextLine(); // Consume newline
                    if (confirm == 1) {
                        employeeMain.removeEmployee(employeeId);
                    } else {
                        System.out.println("Deletion cancelled.");
                    }
                    break;
                case 4: // Exit
                    System.out.println("Exiting employee management.");
                    staffMain();
                    break;
                default:
                    System.out.println("\u001B[31mInvalid option. Please try again.\u001B[0m");
                    Thread.sleep(500);
            }

        } while (true); // Loop until user decides to exit
    }

    public void viewCustomer() {
        List<Customer> customerList = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("customer.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data.length == 7) {
                    Customer c = new Customer(data[0], data[1], data[2], data[3], data[4], data[5], data[6]);
                    customerList.add(c);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading customer file: " + e.getMessage());
        }

        System.out.println("===== Customer List =====");
        System.out.printf("%-5s %-15s %-8s %-12s %-10s %-12s %-4s %-20s%n",
                "ID", "Name", "Gender", "Phone", "Password", "Birthdate", "Age", "Address");
        System.out.println(
                "------------------------------------------------------------------------------------------------------");
        for (Customer c : customerList) {
            System.out.printf("%-5s %-15s %-8s %-12s %-10s %-12s %-4s %-20s%n",
                    c.getId(),
                    c.getName(),
                    c.getGender(),
                    c.getPhone(),
                    maskPassword(c.getPassword()),
                    c.getBirthdateFormatted(),
                    c.getAge(),
                    c.getAddress());
        }
        System.out.print("Enter to continue...");
        Scanner scn = new Scanner(System.in);
        scn.nextLine();
    }

    private String maskPassword(String password) {
        if (password.length() <= 2) {
            return password; // Not enough characters to mask
        }
        StringBuilder masked = new StringBuilder();
        masked.append(password.charAt(0)); // First char
        for (int i = 1; i < password.length() - 1; i++) {
            masked.append("*");
        }
        masked.append(password.charAt(password.length() - 1)); // Last char
        return masked.toString();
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
