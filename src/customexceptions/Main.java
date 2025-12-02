package customexceptions;

import java.util.Scanner;

public class Main {

    // Task 1
    public static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("You must be 18+ to register");
        }
    }

    // Task 2 - simple bank account withdraw demo
    static class BankAccount {
        private int balance;

        public BankAccount(int initialBalance) {
            this.balance = initialBalance;
        }

        public void withdraw(int amount) throws InsufficientBalanceException {
            if (amount > balance) {
                throw new InsufficientBalanceException("Not enough balance to withdraw!");
            }
            balance -= amount;
        }

        public int getBalance() {
            return balance;
        }
    }

    // Task 3 - login check
    public static void login(String username, String password) throws InvalidLoginException {
        String correctUser = "admin";
        String correctPass = "12345";
        if (!correctUser.equals(username) || !correctPass.equals(password)) {
            throw new InvalidLoginException("Invalid credentials, please try again!");
        }
    }

    // Optional marks range check
    public static void checkMarks(int marks) throws MarksOutOfRangeException {
        if (marks < 0 || marks > 100) {
            throw new MarksOutOfRangeException("Marks out of range (0-100)");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Custom Exceptions Demo ===");

        // --- Task 1: Age check ---
        try {
            System.out.print("\nTask 1 - Enter age to register: ");
            int age = Integer.parseInt(sc.nextLine().trim());
            checkAge(age);
            System.out.println("Age OK — registration allowed.");
        } catch (InvalidAgeException e) {
            System.out.println("InvalidAgeException: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid integer for age.");
        }

        // --- Task 2: Withdraw demo ---
        BankAccount acct = new BankAccount(500); // initial balance 500
        System.out.println("\nTask 2 - Bank Withdraw (balance = 500)");
        try {
            System.out.print("Enter amount to withdraw: ");
            int amount = Integer.parseInt(sc.nextLine().trim());
            acct.withdraw(amount);
            System.out.println("Withdrawal successful. New balance: " + acct.getBalance());
        } catch (InsufficientBalanceException e) {
            System.out.println("InsufficientBalanceException: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid integer amount.");
        }

        // --- Task 3: Login demo ---
        System.out.println("\nTask 3 - Login");
        try {
            System.out.print("Username: ");
            String user = sc.nextLine().trim();
            System.out.print("Password: ");
            String pass = sc.nextLine().trim();
            login(user, pass);
            System.out.println("Login successful. Welcome!");
        } catch (InvalidLoginException e) {
            System.out.println("InvalidLoginException: " + e.getMessage());
        }

        // --- Optional Task: Marks ---
        System.out.println("\nOptional - Marks validation");
        try {
            System.out.print("Enter marks (0-100): ");
            int marks = Integer.parseInt(sc.nextLine().trim());
            checkMarks(marks);
            System.out.println("Marks accepted: " + marks);
        } catch (MarksOutOfRangeException e) {
            System.out.println("MarksOutOfRangeException: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid integer for marks.");
        }

        System.out.println("\nDemo finished.");
        sc.close();
    }
}
