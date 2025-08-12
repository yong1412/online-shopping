//Tester, remove after testing
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ViewProduct {
    public void viewProduct() {
        cls();
        String filename = "product.txt";
        String currentCategory = "";

        System.out.println("===== Product List by Category =====");

        try {
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");

                if (parts.length == 9) {
                    // Create Product object with all smartphone specifications
                    Product p = new Product(parts[0], parts[1], parts[2], parts[3], 
                                           parts[4], parts[5], parts[6], parts[7], parts[8]);

                    // Determine category
                    String category = "";
                    
                    if (p.getId().startsWith("O"))
                        category = "Oppo";
                    else if (p.getId().startsWith("I"))
                        category = "iPhone";
                    else if (p.getId().startsWith("S"))
                        category = "Samsung";

                    // Only print header once per category
                    if (!category.equals(currentCategory)) {
                        currentCategory = category;
                        System.out.println("\nBrand: " + currentCategory);
                        System.out.printf("%-8s %-8s %-10s %-26s %-10s %-10s %-8s %-10s %s\n", 
                                         "ID", "Unit", "Price(RM)", "Name", "OS", "Storage", "RAM", "Battery", "Colour");
                    }

                    // Print using overridden toString()
                    System.out.println(p.toString());
                }
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading the file.");
        }

        //System.out.print("Enter to continue...");
        //Scanner scn = new Scanner(System.in);
        //scn.nextLine();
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