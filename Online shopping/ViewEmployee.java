//Tester, remove after testing
import java.io.*;
import java.util.*;

public class ViewEmployee {
    public void viewEmployee() {
        cls();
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

        // ...existing code...
        System.out.println("===== Employee List =====");
        System.out.printf("%-5s %-15s %-8s %-12s %-10s %-20s %-12s %-4s %-10s %-10s%n",
                "ID", "Name", "Gender", "Phone", "Password", "Address", "Birthdate", "Age", "Position", "Salary");
        System.out.println(
                "---------------------------------------------------------------------------------------------------------------");
        for (Employee e : employeeList) {
            System.out.printf("%-5s %-15s %-8s %-12s %-10s %-20s %-12s %-4s %-10s %-10.2f%n",
                    e.getId(),
                    e.getName(),
                    e.getGender(),
                    e.getPhone(),
                    e.getPassword(),
                    e.getAddress(),
                    e.getBirthdateFormatted(),
                    e.getAge(),
                    getPositionFormatted(e.getPosition()),
                    e.getSalary());
        }

        // System.out.print("Enter to continue...");
        // Scanner scn = new Scanner(System.in);
        // scn.nextLine();
    }
    public String getPositionFormatted(String position) {
        switch (position) {
            case "AD":
                return "Admin";
            case "FT":
                return "Full-time";
            case "PT":
                return "Part-time";
            case "DV":
                return "Developer";
            default:
                return "Unknown";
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
