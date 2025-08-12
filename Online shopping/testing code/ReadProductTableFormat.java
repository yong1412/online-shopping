import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadProductTableFormat {
    public static void main(String[] args) {
        String filename = "product.txt";
        String currentCategory = "";

        System.out.println("===== Product List by Category =====\n");

        try {
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");

                if (parts.length == 5) {
                    // Create Product object
                    Product p = new Product(parts[0], parts[1], parts[2], parts[3], parts[4], line, line, line, line);

                    // Determine category
                    String category = "";
                    if (p.getId().startsWith("E")) category = "Electronics";
                    else if (p.getId().startsWith("C")) category = "Clothing";
                    else if (p.getId().startsWith("G")) category = "Groceries";

                    // Only print header once per category
                    if (!category.equals(currentCategory)) {
                        currentCategory = category;
                        System.out.println("\nCategory: " + currentCategory);
                        System.out.printf("%-8s %-8s %-10s %-30s\n", "ID", "Unit", "Price(RM)", "Name");
                    }

                    // Print using overridden toString()
                    System.out.println(p.toString());
                }
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("❌ Error reading the file.");
            e.printStackTrace();
        }
    }
}