import java.util.HashMap;
import java.util.Scanner;

public class BankingSystem {
    private static HashMap<String, BankAccount> accounts = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);
    private static BankAccount loggedInAccount = null;

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== Banking Management System ===");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Check Balance");
            System.out.println("6. Logout");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> login();
                case 3 -> {
                    if (isAuthenticated()) deposit();
                }
                case 4 -> {
                    if (isAuthenticated()) withdraw();
                }
                case 5 -> {
                    if (isAuthenticated()) checkBalance();
                }
                case 6 -> logout();
                case 7 -> System.out.println("Thank you for using the system.");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 7);
    }

    private static void createAccount() {
        System.out.print("Enter Account Number: ");
        String accNo = scanner.nextLine();
        if (accounts.containsKey(accNo)) {
            System.out.println("Account already exists!");
            return;
        }

        System.out.print("Enter Holder Name: ");
        String name = scanner.nextLine();
        System.out.print("Set Username: ");
        String username = scanner.nextLine();
        System.out.print("Set Password: ");
        String password = scanner.nextLine();

        BankAccount newAccount = new BankAccount(accNo, name, username, password);
        accounts.put(accNo, newAccount);
        System.out.println("Account created successfully.");
    }

    private static void login() {
        System.out.print("Enter Account Number: ");
        String accNo = scanner.nextLine();
        BankAccount acc = accounts.get(accNo);

        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Username: ");
        String user = scanner.nextLine();
        System.out.print("Password: ");
        String pass = scanner.nextLine();

        if (acc.authenticate(user, pass)) {
            loggedInAccount = acc;
            System.out.println("Login successful! Welcome, " + acc.getHolderName());
        } else {
            System.out.println("Invalid username or password.");
        }
    }

    private static void logout() {
        if (loggedInAccount != null) {
            System.out.println("Logged out from account: " + loggedInAccount.getAccountNumber());
            loggedInAccount = null;
        } else {
            System.out.println("You are not logged in.");
        }
    }

    private static boolean isAuthenticated() {
        if (loggedInAccount == null) {
            System.out.println("Please log in first.");
            return false;
        }
        return true;
    }

    private static void deposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        loggedInAccount.deposit(amount);
    }

    private static void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        loggedInAccount.withdraw(amount);
    }

    private static void checkBalance() {
        loggedInAccount.displayAccountInfo();
    }
}
