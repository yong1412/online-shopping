import java.io.FileWriter;
import java.io.IOException;

public class ProductFileWriter {
    public static void main(String[] args) {
        String filename = "product.txt";

        String products =
            // Electronics
            "E0001|Smartphone - Vivo Y27 5G|999.00|10|Affordable 5G smartphone with large display and long battery life\n" +
            "E0002|Laptop - ASUS TUF Gaming|4599.00|5|Durable gaming laptop with powerful performance and RGB keyboard\n" +
            "E0003|Power Bank - Huawei 10000mAh|79.00|25|Sleek high-capacity power bank with fast charging support\n" +
            "E0004|Wireless Earbuds - SonicGear TWS 2|129.00|15|True wireless earbuds with touch control and charging case\n" +
            "E0005|Smart TV - Sharp Aquos 40\"|1399.00|7|Full HD Android TV with YouTube, Netflix, and HDMI support\n" +

            // Clothing (Modern Only)
            "C0001|Jacket - Modern Waterproof Hoodie|150.00|20|Sleek waterproof hoodie jacket for daily and outdoor use\n" +
            "C0002|T-shirt - Minimalist Design|39.90|50|Unisex cotton t-shirt with clean modern logo\n" +
            "C0003|Jeans - Slim Fit Stretch|99.00|30|Durable and stretchy slim fit jeans for all-day comfort\n" +
            "C0004|Sneakers - Urban Style|199.00|25|Casual modern sneakers suitable for city walking and travel\n" +
            "C0005|Cap - Adjustable Street Style|49.00|40|Trendy adjustable cap with curved brim and embroidered logo\n" +

            // Groceries
            "G0001|Rice - Beras Faiza Emas 5kg|32.00|40|Premium white rice popular in Malaysian households\n" +
            "G0002|Eggs - Nutriplus Grade A (10 pcs)|6.50|100|Fresh Grade A chicken eggs in carton\n" +
            "G0003|Milk - Goodday Full Cream 1L|6.90|60|Rich full-cream UHT milk from local dairy\n" +
            "G0004|Bread - Massimo Sandwich Loaf|4.80|80|Soft white bread perfect for toast and sandwiches\n" +
            "G0005|Coffee - Aik Cheong Kopi-O 3-in-1|10.00|70|Instant strong black coffee sachets, made in Melaka\n";

        try {
            FileWriter writer = new FileWriter(filename);
            writer.write(products);
            writer.close();
            System.out.println("✅ Product list has been written to " + filename);
        } catch (IOException e) {
            System.out.println("❌ Error writing to file.");
            e.printStackTrace();
        }
    }
}
