import java.io.*;
import java.util.*;

public class AddStaff {
    private static int age;

    public void addStaff() throws InterruptedException {
        Scanner scn = new Scanner(System.in);
        String fileName = "employee.txt";
        List<Employee> employees = new ArrayList<>();

        // Read existing staff data
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 9) {
                    Employee e = new Employee(parts[0], parts[1], parts[2], parts[3],
                            parts[4], parts[5], parts[6], parts[7], parts[8]);
                    employees.add(e);
                }
            }
        } catch (IOException e) {
            // No file yet, start fresh
        }

        cls();
        System.out.println("=== Add New Staff ===");

        // ID Prefix choice
        System.out.println("Choose staff type:");
        System.out.println("1. Admin (AD)");
        System.out.println("2. Full-time (FT)");
        System.out.println("3. Part-time (PT)");
        System.out.println("4. Developer (DV)");
        System.out.println("5. Back");
        System.out.print("Enter choice (1-5): ");
        int choice = scn.nextInt();
        scn.nextLine(); // consume newline

        String prefix = "";
        switch (choice) {
            case 1:
                prefix = "AD";
                break;
            case 2:
                prefix = "FT";
                break;
            case 3:
                prefix = "PT";
                break;
            case 4:
                prefix = "DV";
                break;
            case 5:
                StaffMain staffMain = new StaffMain();
                staffMain.employeeManagement();
                return; // back
            default:
                System.out.println("Invalid choice. Exiting.");
                return;
        }

        // Name
        System.out.print("Enter full name: ");
        String name = scn.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty. Exiting.");
            return;
        }

        // Gender (1 or 2)
        String gender = "";
        while (true) {
            System.out.print("Enter gender (1=Male, 2=Female): ");
            String g = scn.nextLine().trim();
            if (g.equals("1")) {
                gender = "M";
                break;
            } else if (g.equals("2")) {
                gender = "F";
                break;
            } else
                System.out.println("Invalid choice. Please enter 1 or 2.");
        }

        // Phone number validation
        String phone = "";
        while (true) {
            System.out.print("Enter phone number (10-11 digits, numbers only): ");
            phone = scn.nextLine().trim();
            if (phone.matches("\\d{10,11}"))
                break;
            System.out.println("Invalid phone number. Try again.");
        }

        // Password
        System.out.print("Enter password: ");
        String password = scn.nextLine().trim();
        if (password.isEmpty()) {
            System.out.println("Password cannot be empty. Exiting.");
            return;
        }

        // City
        System.out.print("Enter city: ");
        String address = scn.nextLine().trim();
        if (address.isEmpty()) {
            System.out.println("City cannot be empty. Exiting.");
            return;
        }

        // Date of Birth
        String birthdate = "";
        while (true) {
            System.out.print("Enter Birthdate (YYMMDD): ");
            birthdate = scn.nextLine().trim();
            if (birthdate.matches("\\d{6}"))
                break;
            System.out.println("Invalid DOB format. Try again.");
        }

        // Salary
        double salary = 0;
        double rate = 0;
        double hours = 0;
        while (true) {
            if (prefix.equals("PT")) {
                System.out.print("Enter hourly rate. (RM/hour): ");
                try {
                    do {
                        rate = scn.nextDouble();
                        scn.nextLine(); // consume newline
                        if (!(rate > 0)) {
                            System.out.println("Hourly rate must be positive.");
                        }
                    } while (!(rate > 0));
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter a valid hourly rate.");
                    scn.nextLine();
                }
                System.out.print("Hour: ");
                hours = scn.nextDouble();
                scn.nextLine(); // consume newline
                salary = hours * rate; // Calculate total salary based on hours worked
                break;
            } else {
                try {
                    System.out.print("Enter salary (RM): ");
                    salary = scn.nextDouble();
                    scn.nextLine(); // consume newline
                    if (salary > 0)
                        break;
                    System.out.println("Salary must be positive.");
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter a valid salary.");
                    scn.nextLine();
                }
            }
        }

        // Generate new ID
        String newId = generateNextId(employees, prefix);

        // Create employee
        Employee newEmployee = new Employee(newId, name, gender, phone, password, address, birthdate, prefix,
                String.format("%.2f", salary));
        employees.add(newEmployee);

        // Show confirmation
        cls();
        System.out.println("=== Staff Details Entered ===");
        System.out.println("ID        : " + newEmployee.getId());
        System.out.println("Name      : " + newEmployee.getName());
        System.out.println("Position  : " + newEmployee.getPosition());
        System.out.println("Phone     : " + newEmployee.getPhone());
        System.out.println("Gender    : " + newEmployee.getGender());
        System.out.println("City      : " + newEmployee.getAddress());
        System.out.println("Birthdate : " + getBirthdateFormatted(newEmployee.getBirthdate()));
        System.out.println("Age       : " + age);
        System.out.printf("Salary   : RM %.2f\n", newEmployee.getSalary());
        System.out.println("=============================");
        System.out.print("Confirm add new staff? (Enter to confirm, N to cancel): ");

        String confirm = scn.nextLine().trim();
        if (confirm.isEmpty()) {
            // Sort by prefix & ID
            employees.sort(Comparator
                    .comparing((Employee e) -> e.getId().substring(0, 2))
                    .thenComparingInt(e -> Integer.parseInt(e.getId().substring(2))));

            // Write back to file
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
                for (Employee e : employees) {
                    writer.write(e.getId() + "|" + e.getName() + "|" + e.getGender() + "|" +
                            e.getPhone() + "|" + e.getPassword() + "|" + e.getAddress() + "|" +
                            e.getBirthdate() + "|" + e.getPosition() + "|" + e.getSalary());
                    writer.newLine();
                }
                System.out.println("Staff added successfully! New ID: " + newEmployee.getId());
            } catch (IOException e) {
                System.out.println("Error writing file: " + e.getMessage());
            }
        } else {
            System.out.println("Cancelled.");
        }
    }

    private static String generateNextId(List<Employee> employees, String prefix) {
        int max = 0;
        for (Employee e : employees) {
            if (e.getId().startsWith(prefix)) {
                try {
                    int num = Integer.parseInt(e.getId().substring(2));
                    if (num > max)
                        max = num;
                } catch (NumberFormatException ignored) {
                }
            }
        }
        return prefix + String.format("%03d", max + 1);
    }

    public String getBirthdateFormatted(String birthdate) {
        if (birthdate.length() != 6)
            return birthdate;

        char[] src = birthdate.toCharArray();
        char[] dd = new char[2], mm = new char[2], yy = new char[2];

        System.arraycopy(src, 4, dd, 0, 2); // day
        System.arraycopy(src, 2, mm, 0, 2); // month
        System.arraycopy(src, 0, yy, 0, 2); // year

        int year = Integer.parseInt(new String(yy));
        if (year >= 50) {
            year += 1900;
        } else {
            year += 2000;
        }

        age = 2025 - year;

        return new String(dd) + "-" + new String(mm) + "-" + year;

    }

    public static void cls() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
