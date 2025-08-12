import java.util.Scanner;

public class SimpleLogin {

    public static void main(String[] args) {
        // Hardcoded valid credentials
        String validUsername = "admin";
        String validPassword = "1234";

        // Create Scanner to get input
        Scanner scanner = new Scanner(System.in);

        // Ask for username
        System.out.print("Enter username: ");
        String inputUsername = scanner.nextLine();

        // Ask for password
        System.out.print("Enter password: ");
        String inputPassword = scanner.nextLine();

        // Check credentials
        if (inputUsername.equals(validUsername) && inputPassword.equals(validPassword)) {
            System.out.println("Login successful!");
        } else {
            System.out.println("Invalid username or password.");
        }

        // Close the scanner
        scanner.close();
    }
}
