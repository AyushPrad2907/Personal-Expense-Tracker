import java.io.*;

public class AuthManager {
    private static final File USERS_FILE = StoragePaths.getUsersFile();

    // Register a new user (username must be unique)
    public static boolean registerUser(String username, String password) {
        // basic check for duplicate
        if (validateUserExists(username)) {
            System.out.println("Username already exists. Choose another.");
            return false;
        }
        StoragePaths.ensureDataDirectoryExists();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(USERS_FILE, true))) {
            bw.write(username + "," + password);
            bw.newLine();
            return true;
        } catch (IOException e) {
            System.out.println("Error during registration: " + e.getMessage());
            return false;
        }
    }

    public static boolean validateUser(String username, String password) {
        try (BufferedReader br = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", 2);
                if (parts.length == 2 && parts[0].equals(username) && parts[1].equals(password)) {
                    return true;
                }
            }
        } catch (FileNotFoundException fnf) {
            // users file not found -> no users registered yet
            return false;
        } catch (IOException e) {
            System.out.println("Error during login check: " + e.getMessage());
        }
        return false;
    }

    private static boolean validateUserExists(String username) {
        try (BufferedReader br = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", 2);
                if (parts.length >= 1 && parts[0].equals(username)) return true;
            }
        } catch (FileNotFoundException fnf) {
            return false;
        } catch (IOException e) {
            System.out.println("Error checking existing users: " + e.getMessage());
        }
        return false;
    }
}