import java.io.*;
import java.util.*;

public class EmployeeMain {
    Customer employee = new Customer();

    public void updateEmployee(String employeeId) {
        List<String> lines = new ArrayList<>();
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader("employee.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts[0].equalsIgnoreCase(employeeId)) {
                    found = true;
                    Scanner sc = new Scanner(System.in);
                    System.out.println("Current Employee Details:");
                    System.out.println("ID       : " + parts[0]);
                    System.out.println("Name     : " + parts[1]);
                    System.out.println("1. Name");
                    System.out.println("2. Birth Date");
                    System.out.println("3. Gender");
                    System.out.println("4. Phone");
                    System.out.println("5. Address");
                    System.out.print("Select field to update (1-5): ");
                    int choice = sc.nextInt();
                    sc.nextLine(); // consume newline

                    switch (choice) {
                        case 1: // Update Name
                            String name;
                            do {
                                System.out.print("Enter new name: ");
                                name = sc.nextLine().trim();
                                if (name.isEmpty()) {
                                    System.out.println("Name cannot be empty.");
                                }
                            } while (name.isEmpty());
                            parts[1] = name;
                            break;

                        case 2: // Update Birth Date (yymmdd)
                            String birthDate;
                            while (true) {
                                System.out.print("Enter new birth date (yymmdd): ");
                                birthDate = sc.nextLine().trim();
                                if (birthDate.matches("\\d{6}")) {
                                    parts[6] = birthDate; // assuming birthdate is at index 6
                                    break;
                                } else {
                                    System.out.println("Invalid format! Please enter 6 digits in yymmdd format.");
                                }
                            }
                            break;

                        case 3: // Update Gender (1 = Male, 2 = Female)
                            String gender;
                            while (true) {
                                System.out.print("Enter gender (1 = Male, 2 = Female): ");
                                gender = sc.nextLine().trim();
                                if (gender.equals("1")) {
                                    parts[2] = "M"; // store as M
                                    break;
                                } else if (gender.equals("2")) {
                                    parts[2] = "F"; // store as F
                                    break;
                                } else {
                                    System.out.println("Invalid choice! Please enter 1 or 2.");
                                }
                            }
                            break;

                        case 4: // Update Phone (must be digits and 10–15 chars)
                            String phone;
                            while (true) {
                                System.out.print("Enter new phone number: ");
                                phone = sc.nextLine().trim();
                                if (phone.matches("\\d{10,15}")) {
                                    parts[3] = phone;
                                    break;
                                } else {
                                    System.out
                                            .println("Invalid phone number! Please enter only digits (10–15 numbers).");
                                }
                            }
                            break;

                        case 5: // Update Address
                            String address;
                            do {
                                System.out.print("Enter new address: ");
                                address = sc.nextLine().trim();
                                if (address.isEmpty()) {
                                    System.out.println("Address cannot be empty.");
                                }
                            } while (address.isEmpty());
                            parts[5] = address;
                            break;

                        default:
                            System.out.println("Invalid choice! No changes made.");
                            continue;
                    }

                    // Rebuild updated record
                    line = String.join("|", parts);
                }
                lines.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (!found) {
            System.out.println("Employee ID not found!");
            return;
        }

        // Save back to file (preserve order)
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("employee.txt"))) {
            for (String l : lines) {
                bw.write(l);
                bw.newLine();
            }
            System.out.println("Employee updated successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void changeSalary(String employeeId) {
        List<String> lines = new ArrayList<>();
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader("employee.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts[0].equalsIgnoreCase(employeeId)) {
                    found = true;
                    System.out.println("Current Salary: " + parts[8]);

                    Scanner sc = new Scanner(System.in);
                    System.out.print("Enter new salary: ");
                    parts[8] = sc.nextLine();

                    line = String.join("|", parts);
                }
                lines.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (!found) {
            System.out.println("Employee ID not found!");
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("employee.txt"))) {
            for (String l : lines) {
                bw.write(l);
                bw.newLine();
            }
            System.out.println("Salary updated successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void removeEmployee(String employeeId) throws InterruptedException {
        List<String> lines = new ArrayList<>();
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader("employee.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts[0].equalsIgnoreCase(employeeId)) {
                    found = true;
                    continue; // skip this line (delete)
                }
                lines.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (!found) {
            System.out.println("Employee ID not found!");
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("employee.txt"))) {
            for (String l : lines) {
                bw.write(l);
                bw.newLine();
            }
            System.out.println("Employee removed successfully!");
            Thread.sleep(500);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
