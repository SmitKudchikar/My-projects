package PasswordManager;

import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("==== PASSWORD MANAGER ====");

        // Registration
        if (!AuthService.isRegistered()) {
            System.out.print("Set Master Password: ");
            String password = sc.nextLine();
            AuthService.register(password);
            System.out.println("Registered successfully!\n");
        }

        // Login
        System.out.print("Enter Master Password: ");
        String input = sc.nextLine();

        if (!AuthService.login(input)) {
            System.out.println("Wrong Password!");
            return;
        }

        System.out.println("Login Successful!\n");

        // Load credentials
        ArrayList<Credential> list = FileService.loadCredentials();

        while (true) {
            System.out.println("\n1. Add Password");
            System.out.println("2. View All");
            System.out.println("3. Search");
            System.out.println("4. Delete");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Website: ");
                    String site = sc.nextLine();

                    System.out.print("Username: ");
                    String user = sc.nextLine();

                    System.out.print("Password: ");
                    String pass = sc.nextLine();

                    String encrypted = EncryptionUtil.encrypt(pass);

                    list.add(new Credential(site, user, encrypted));
                    FileService.saveCredentials(list);

                    System.out.println("Saved successfully!");
                    break;

                case 2:
                    if (list.isEmpty()) {
                        System.out.println("No data found.");
                        break;
                    }

                    for (Credential c : list) {
                        String decrypted = EncryptionUtil.decrypt(c.getEncryptedPassword());

                        System.out.println("\nWebsite: " + c.getWebsite());
                        System.out.println("Username: " + c.getUsername());
                        System.out.println("Password: " + decrypted);
                    }
                    break;

                case 3:
                    System.out.print("Enter website to search: ");
                    String search = sc.nextLine();

                    boolean found = false;

                    for (Credential c : list) {
                        if (c.getWebsite().equalsIgnoreCase(search)) {
                            String decrypted = EncryptionUtil.decrypt(c.getEncryptedPassword());

                            System.out.println("\nFound!");
                            System.out.println("Username: " + c.getUsername());
                            System.out.println("Password: " + decrypted);

                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter website to delete: ");
                    String del = sc.nextLine();

                    Iterator<Credential> iterator = list.iterator();
                    boolean removed = false;

                    while (iterator.hasNext()) {
                        Credential c = iterator.next();

                        if (c.getWebsite().equalsIgnoreCase(del)) {
                            iterator.remove();
                            removed = true;
                        }
                    }

                    if (removed) {
                        FileService.saveCredentials(list);
                        System.out.println("Deleted successfully!");
                    } else {
                        System.out.println("Not found.");
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}