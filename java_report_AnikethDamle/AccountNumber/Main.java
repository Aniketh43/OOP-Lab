package AccountNumber;

import java.util.Scanner;

// Account class with Account Number, Balance, deposit, and withdraw
class Account {
    private String accountNumber;
    private double balance;

    public Account(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: Rs. " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: Rs. " + amount);
        } else if (amount > balance) {
            System.out.println("Insufficient balance for withdrawal!");
        } else {
            System.out.println("Invalid withdrawal amount.");
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }
}

// Report class to generate transaction reports
class TransactionReport {
    public void generateReport(Account acc, String lastAction, double amount) {
        System.out.println("\n=========== TRANSACTION REPORT ===========");
        System.out.println("Account Number  : " + acc.getAccountNumber());
        System.out.println("Last Action     : " + lastAction);
        System.out.println("Action Amount   : Rs. " + amount);
        System.out.println("Current Balance : Rs. " + acc.getBalance());
        System.out.println("==========================================\n");
    }
}

// Main application
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // User enters account details
        System.out.print("Enter Account Number: ");
        String accNum = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double initialBal = sc.nextDouble();

        Account myAccount = new Account(accNum, initialBal);
        TransactionReport report = new TransactionReport();

        int choice;
        do {
            System.out.println("\n--- Banking Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double depAmount = sc.nextDouble();
                    myAccount.deposit(depAmount);
                    report.generateReport(myAccount, "Deposit", depAmount);
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withAmount = sc.nextDouble();
                    myAccount.withdraw(withAmount);
                    report.generateReport(myAccount, "Withdrawal", withAmount);
                    break;

                case 3:
                    System.out.println("Exiting application...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 3);

        sc.close();
    }
}
