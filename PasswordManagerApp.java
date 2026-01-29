import java.util.*;

public class PasswordManagerApp {

    private static final Scanner sc = new Scanner(System.in);
    private static final PasswordService service = new PasswordService();
    private static boolean running = true;

    public static void main(String[] args) {
        try {
            service.load();
            showBanner();
            while (running) {
                showMenu();
                int choice = readChoice();
                handleChoice(choice);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            exitApp();
        }
    }

    private static void showBanner() {
        System.out.println("======================================");
        System.out.println("        SECURE PASSWORD MANAGER       ");
        System.out.println("======================================");
    }

    private static void showMenu() {
        System.out.println("\n1. Add New Password");
        System.out.println("2. View All Passwords");
        System.out.println("3. Search by Website");
        System.out.println("4. Update Password");
        System.out.println("5. Delete Password");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    private static int readChoice() {
        while (!sc.hasNextInt()) {
            System.out.print("Enter valid number: ");
            sc.next();
        }
        int ch = sc.nextInt();
        sc.nextLine();
        return ch;
    }

    private static void handleChoice(int ch) throws Exception {
        switch (ch) {
            case 1: addUI(); break;
            case 2: viewAllUI(); break;
            case 3: searchUI(); break;
            case 4: updateUI(); break;
            case 5: deleteUI(); break;
            case 6: running = false; break;
            default: System.out.println("Invalid choice.");
        }
    }

    private static void addUI() {
        System.out.print("Website: ");
        String site = sc.nextLine();
        System.out.print("Username: ");
        String user = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();

        service.addEntry(new PasswordEntry(site, user, pass));
        System.out.println("Saved successfully.");
    }

    private static void viewAllUI() {
        List<PasswordEntry> list = service.getAll();
        if (list.isEmpty()) {
            System.out.println("No passwords stored.");
            return;
        }
        for (PasswordEntry p : list) {
            System.out.println(p);
        }
    }

    private static void searchUI() {
        System.out.print("Enter website: ");
        String site = sc.nextLine();
        PasswordEntry p = service.search(site);
        System.out.println(p != null ? p : "Not Found");
    }

    private static void updateUI() {
        System.out.print("Enter website: ");
        String site = sc.nextLine();
        PasswordEntry p = service.search(site);
        if (p == null) {
            System.out.println("Website not found.");
            return;
        }
        System.out.print("New Username: ");
        String user = sc.nextLine();
        System.out.print("New Password: ");
        String pass = sc.nextLine();
        p.setUsername(user);
        p.setPassword(pass);
        System.out.println("Updated successfully.");
    }

    private static void deleteUI() {
        System.out.print("Enter website: ");
        String site = sc.nextLine();
        boolean removed = service.delete(site);
        System.out.println(removed ? "Deleted successfully." : "Website not found.");
    }

    private static void exitApp() {
        try {
            service.save();
            System.out.println("Data saved.");
        } catch (Exception e) {
            System.out.println("Save error: " + e.getMessage());
        }
        sc.close();
        System.out.println("Application closed.");
    }
}
