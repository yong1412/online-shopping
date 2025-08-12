import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Login {
    AShoppingMenu menu = new AShoppingMenu();
    Scanner scn = new Scanner(System.in);
    Session session = new Session();
    Employee emp = new Employee();
    StaffMain staffMain = new StaffMain();

    public void login() throws InterruptedException {
        cls();

        System.out.println("Login as:");
        System.out.println("1. User");
        System.out.println("2. Staff");
        System.out.println("3. Register as new user");
        System.out.println("\n4. Back");
        System.out.print("Option: ");

        int option;
        try {
            option = scn.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("\n\u001B[31mInvalid input, try again!\u001B[0m");
            // Thread.sleep(900);
            scn.nextLine(); // Clear the scanner buffer
            login(); // Loop back
            return;
        }
        switch (option) {
            case 1:
                scn.nextLine();
                System.out.print("\nEnter User Name: ");
                String userName = scn.nextLine();

                System.out.print("Password: ");
                String userPassword = scn.nextLine();

                if (checkPassWord(userName, userPassword, option)) {
                    // System.out.println("Hi, " + userName);
                    session.setUser(userName);
                    // Thread.sleep(1000);
                    menu.shoppingMenu();
                } else {
                    System.out.println("No user found!");
                    Thread.sleep(1000);
                }
                login();
                break;

            case 2:
                scn.nextLine();
                System.out.print("\nEnter Staff ID (FT001): ");
                String staffId = scn.nextLine(); // EXP: FT004

                System.out.print("Password: ");
                String staffPassword = scn.nextLine();

                if (checkPassWord(staffId, staffPassword, option)) {
                    StaffMain staff = new StaffMain();
                    staff.staffMain();
                } else {
                    System.out.println("No user found!");
                    Thread.sleep(1000);
                }
                login();

                break;

            case 3:
                scn.nextLine();
                Register();

            case 4:
                AShoppingMenu shopping = new AShoppingMenu();
                shopping.shoppingMenu();

            default:
                System.out.println("\n\u001B[31mNo such option, try again!\u001B[0m");
                login();
                break;
        }
    }

    public static void cls() {
        System.out.print("\033[H\033[2J");
    }

    public Boolean checkPassWord(String user, String password, int option) {
        String fileName = (option == 1) ? "customer.txt" : "employee.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|");

                if (option == 1 && data.length == 7) {
                    Customer c = new Customer(data[0], data[1], data[2], data[3], data[4], data[5], data[6]);
                    if (user.equals(c.getName()) && password.equals(c.getPassword())) {
                        return true;
                    }
                } else if (option != 1 && data.length == 9) {
                    Employee e = new Employee(data[0], data[1], data[2], data[3], data[4], data[5], data[6], data[7],
                            data[8]);
                    if (user.equals(e.getId()) && password.equals(e.getPassword())) {
                        session.setUser(e.getName());
                        return true;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading " + fileName + ": " + e.getMessage());
        }

        return false;
    }

    public void Register() {
        cls(); // Clear screen

        String id = generateCustomerID("customer.txt"); // auto-generate

        System.out.println("=== Register a New Account ===\n");

        System.out.print("Name: ");
        String name = scn.nextLine();

        System.out.print("Gender (M/F): ");
        String gender = scn.nextLine();

        System.out.print("Phone Number: ");
        String phone = scn.nextLine();

        System.out.print("Password: ");
        String password = scn.nextLine();

        System.out.print("Address: ");
        String address = scn.nextLine();

        System.out.print("Birthdate (YYMMDD): ");
        String birthdate = scn.nextLine();

        Customer customer = new Customer(id, name, gender, phone, password, address, birthdate);

        cls();

        // Display registered user
        System.out.println("--- Registered Info ---");
        System.out.println("ID       : " + id);
        System.out.println("Name     : " + name);
        System.out.println("Gender   : " + gender);
        System.out.println("Phone    : " + phone);
        System.out.println("Password : " + password);
        System.out.println("Address  : " + address);
        System.out.println("Birthdate: " + customer.getBirthdateFormatted());
        System.out.print("Are you sure it is correct? (Press Enter to continue, type N to cancel): ");
        String input = scn.nextLine();

        if (input.isEmpty()) {
            // write into customer.txt at the very last line
            try (java.io.FileWriter fw = new java.io.FileWriter("customer.txt", true)) {
                fw.write("\n" + customer.getId() + "|" +
                        customer.getName() + "|" +
                        customer.getGender() + "|" +
                        customer.getPhone() + "|" +
                        customer.getPassword() + "|" +
                        customer.getAddress() + "|" +
                        customer.getBirthdate());
                System.out.println("\n\u001B[32mRegistration successful!\u001B[0m");
                System.out.print("Press Enter to continue...");
                scn.nextLine();

            } catch (IOException e) {
                System.out.println("\n\u001B[31mError writing to file: " + e.getMessage() + "\u001B[0m");
            }
        } else {
            System.out.println("\n\u001B[31mCancelled.\u001B[0m");
            System.out.print("Press Enter to continue...");
            scn.nextLine();
            return; // exits the method
        }

    }

    public String generateCustomerID(String filename) {
        int max = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith("CU")) {
                    String numberPart = line.substring(2, 5); // CU001 → 001
                    int num = Integer.parseInt(numberPart);
                    if (num > max) {
                        max = num;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("File not found or error reading file.");
        }

        // Format the next ID with 3 digits, e.g., CU006
        return String.format("CU%03d", max + 1);
    }

}
