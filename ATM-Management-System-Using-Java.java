import java.util.ArrayList;
import java.util.Scanner;

class ATM {
    private String pin;
    private double balance;
    private ArrayList<String> transactionHistory;

    // Constructor
    public ATM(String pin, double balance) {
        this.pin = pin;
        this.balance = balance;
        this.transactionHistory = new ArrayList<>();
    }

    // Authenticate user
    public boolean authenticate(String enteredPin) {
        if (enteredPin.equals(pin)) {
            System.out.println("Authentication successful!");
            return true;
        } else {
            System.out.println("Incorrect PIN. Please try again.");
            return false;
        }
    }

    // Check balance
    public void checkBalance() {
        System.out.println("Your current balance is: $" + balance);
    }

    // Deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add("Deposited: $" + amount);
            System.out.println("Successfully deposited $" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add("Withdrew: $" + amount);
            System.out.println("Successfully withdrew $" + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    // Change PIN
    public void changePin(String oldPin, String newPin) {
        if (oldPin.equals(pin)) {
            pin = newPin;
            System.out.println("PIN changed successfully!");
        } else {
            System.out.println("Incorrect PIN. Unable to change PIN.");
        }
    }

    // Show transaction history
    public void showTransactionHistory() {
        if (!transactionHistory.isEmpty()) {
            System.out.println("Transaction History:");
            for (String transaction : transactionHistory) {
                System.out.println(transaction);
            }
        } else {
            System.out.println("No transactions yet.");
        }
    }

    // ATM menu
    public void menu() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- ATM Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Change PIN");
            System.out.println("5. View Transaction History");
            System.out.println("6. Exit");
            System.out.print("Enter your choice (1-6): ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    System.out.print("Enter deposit amount: ");
                    deposit(sc.nextDouble());
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    withdraw(sc.nextDouble());
                    break;
                case 4:
                    System.out.print("Enter old PIN: ");
                    String oldPin = sc.next();
                    System.out.print("Enter new PIN: ");
                    String newPin = sc.next();
                    changePin(oldPin, newPin);
                    break;
                case 5:
                    showTransactionHistory();
                    break;
                case 6:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}

public class ATMMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ATM atm = new ATM("1234", 1000); // Initial PIN and balance

        System.out.println("Welcome to the ATM!");
        int attempts = 3;

        while (attempts > 0) {
            System.out.print("Enter your PIN: ");
            String enteredPin = sc.next();

            if (atm.authenticate(enteredPin)) {
                atm.menu();
                break;
            } else {
                attempts--;
                System.out.println("You have " + attempts + " attempts left.");
            }

            if (attempts == 0) {
                System.out.println("Too many failed attempts. Exiting ATM.");
            }
        }
    }
}
