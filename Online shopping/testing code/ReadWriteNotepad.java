import java.io.*;
import java.util.Scanner;

public class ReadWriteNotepad {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String filename = "note.txt";

        // 1. Write to the file
        try {
            FileWriter writer = new FileWriter(filename); // overwrite mode
            System.out.println("Enter text to save in note.txt (type 'exit' to finish):");

            while (true) {
                String line = scanner.nextLine();
                if (line.equalsIgnoreCase("exit")) {
                    break;
                }
                writer.write(line + System.lineSeparator());
            }

            writer.close();
            System.out.println("Text has been saved to " + filename + "\n");

        } catch (IOException e) {
            System.out.println("Error writing to file.");
            e.printStackTrace();
        }

        // 2. Read from the file
        System.out.println("Reading content from " + filename + ":\n");
        try {
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading the file.");
            e.printStackTrace();
        }

        scanner.close();
    }
}
