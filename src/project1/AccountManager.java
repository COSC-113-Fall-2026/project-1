package project1;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class AccountManager {

    private UserAccount[] accounts = new UserAccount[100];
    private int count = 0;
    private String filename;

    public AccountManager(String filename) {
        this.filename = filename;
        loadAccounts();
    }

    private boolean validField(String value) {
        if (value == null || value.trim().isEmpty()) {
            return false;
        }
        if (value.contains("|") || value.contains("\n") || value.contains("\r")) {
            return false;
        }
        return true;
    }

    private void loadAccounts() {
        count = 0;

        try {
            Scanner input = new Scanner(new File(filename));

            while (input.hasNextLine() && count < accounts.length) {
                String line = input.nextLine();

                if (line.trim().isEmpty()) {
                    continue;
                }

        
                String[] data = line.split("\\|", -1);

                if (data.length != 4) {
                    System.out.println("Skipping an invalid account record.");
                    continue;
                }

                String username = data[0];
                String password = data[1];
                String role = data[2];
                String facultyId = data[3];

                if (!validField(username) || !validField(password)) {
                    System.out.println("Skipping an invalid account record.");
                    continue;
                }

                if (!role.equals("ADMIN") && !role.equals("FACULTY")) {
                    System.out.println("Skipping account with invalid role.");
                    continue;
                }

                if (role.equals("FACULTY") && !validField(facultyId)) {
                    System.out.println("Skipping faculty account without a faculty ID.");
                    continue;
                }

                if (findByUsername(username) != null) {
                    System.out.println("Skipping duplicate username: " + username);
                    continue;
                }

                if (role.equals("FACULTY") && facultyIdExists(facultyId)) {
                    System.out.println("Skipping duplicate faculty ID: " + facultyId);
                    continue;
                }

                accounts[count] = new UserAccount(username, password, role, facultyId);
                count++;
            }

            input.close();

        } catch (FileNotFoundException e) {
            System.out.println("Could not find account file: " + filename);
        }
    }

    public UserAccount findByUsername(String username) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].getUsername().equalsIgnoreCase(username)) {
                return accounts[i];
            }
        }
        return null;
    }

    public UserAccount findByUsername(String username, String role) {
        UserAccount account = findByUsername(username);
        if (account != null && account.getRole().equals(role)) {
            return account;
        }
        return null;
    }

    private boolean facultyIdExists(String facultyId) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].getRole().equals("FACULTY")
                    && accounts[i].getFacultyId().equalsIgnoreCase(facultyId)) {
                return true;
            }
        }
        return false;
    }

    public UserAccount login(String username, String password) {
        UserAccount account = findByUsername(username);
        if (account != null && account.checkPassword(password)) {
            return account;
        }
        return null;
    }

    public boolean createFacultyAccount(String username, String password, String facultyId) {
        if (!validField(username) || !validField(password) || !validField(facultyId)) {
            System.out.println("All fields are required. Do not enter | characters.");
            return false;
        }

        if (findByUsername(username) != null || facultyIdExists(facultyId)) {
            System.out.println("Username or faculty ID already exists.");
            return false;
        }

        if (count >= accounts.length) {
            System.out.println("Account list is full.");
            return false;
        }

        accounts[count] = new UserAccount(username, password, "FACULTY", facultyId);
        count++;

        if (!saveAccounts()) {
            count--;
            accounts[count] = null;
            return false;
        }

        return true;
    }

    public boolean changeFacultyPassword(String username, String newPassword) {
        UserAccount account = findByUsername(username, "FACULTY");

        if (account == null || !validField(newPassword)) {
            System.out.println("Faculty account not found or password is invalid.");
            return false;
        }

        for (int i = 0; i < count; i++) {
            if (accounts[i] == account) {
                UserAccount oldAccount = accounts[i];
                accounts[i] = new UserAccount(account.getUsername(), newPassword,
                        "FACULTY", account.getFacultyId());

                if (!saveAccounts()) {
                    accounts[i] = oldAccount;
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public void showFacultyAccounts() {
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (accounts[i].getRole().equals("FACULTY")) {
                System.out.println(accounts[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No faculty accounts found.");
        }
    }

    private boolean saveAccounts() {
        try {
            PrintWriter output = new PrintWriter(filename);

            for (int i = 0; i < count; i++) {
                output.println(accounts[i].toFileLine());
            }

            output.close();

            if (output.checkError()) {
                System.out.println("Error writing account file.");
                return false;
            }
            return true;

        } catch (FileNotFoundException e) {
            System.out.println("Could not save account file: " + filename);
            return false;
        }
    }
}

