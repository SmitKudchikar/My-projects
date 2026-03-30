package PasswordManager;

import java.io.*;
import java.security.MessageDigest;

public class AuthService {

    private static final String FILE_NAME = "master.dat";

    public static String hashPassword(String password) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(password.getBytes());

        StringBuilder hex = new StringBuilder();
        for (byte b : hash) {
            hex.append(String.format("%02x", b));
        }
        return hex.toString();
    }

    public static void register(String password) throws Exception {
        String hashed = hashPassword(password);

        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            writer.write(hashed);
        }
    }

    public static boolean login(String password) throws Exception {
        String hashedInput = hashPassword(password);

        BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
        String storedHash = reader.readLine();
        reader.close();

        return hashedInput.equals(storedHash);
    }

    public static boolean isRegistered() {
        File file = new File(FILE_NAME);
        return file.exists();
    }
}