//Tester, remove after testing
import java.io.*;
import java.util.*;

public class ViewCustomer {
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
        System.out.println("------------------------------------------------------------------------------------------------------");
        for (Customer c : customerList) {
            System.out.printf("%-5s %-15s %-8s %-12s %-10s %-12s %-4s %-20s%n",
                c.getId(),
                c.getName(),
                c.getGender(),
                c.getPhone(),
                c.getPassword(),
                c.getBirthdateFormatted(),
                c.getAge(),
                c.getAddress());
        }
        System.out.print("Enter to continue...");
        Scanner scn = new Scanner(System.in);
        scn.nextLine();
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
