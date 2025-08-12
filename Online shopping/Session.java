import java.io.*;

public class Session {
    private final String FILE_PATH = "session.txt";

    public Session() {
        // Optional: you can preload if needed
    }

    public String getUser() { //read from session.txt
        String userNameFromFile = "Guest"; // Default if file is empty or not found

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line = reader.readLine();
            if (line != null && !line.trim().isEmpty()) {
                userNameFromFile = line.trim();
            }
        } catch (IOException e) {
            //System.out.println("Error reading username from file: " + e.getMessage());
        }

        //System.out.println("Get username from file: " + userNameFromFile);
        return userNameFromFile;
    }

    public void setUser(String userName) { //set to session.txt
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            writer.write(userName);
        } catch (IOException e) {
            System.out.println("Failed to write username to file: " + e.getMessage());
        }

        //System.out.println("Set username to file: " + userName);
    }

    public void clearSession() {
        File file = new File(FILE_PATH);
        if (file.exists()) {
            if (file.delete()) {
                //System.out.println("Session cleared.");
            } else {
                System.out.println("Failed to clear session.");
            }
        }
    }
}
