import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Task6_BasicBankingSystem {

    static class InsufficientFundsException extends Exception {
        public InsufficientFundsException(String message) {
            super(message);
        }
    }

    static class Account {
        protected String accountNumber;
        protected String holderName;
        protected double balance;
        protected List<String> transactionHistory = new ArrayList<>();

        public Account(String accountNumber, String holderName, double initialBalance) {
            this.accountNumber = accountNumber;
            this.holderName = holderName;
            this.balance = initialBalance;
            transactionHistory.add("Account opened with balance: " + initialBalance);
        }

        public void deposit(double amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Deposit amount must be positive.");
            }
            balance += amount;
            transactionHistory.add("Deposited: " + amount);
        }

        public void withdraw(double amount) throws InsufficientFundsException {
            if (amount <= 0) {
                throw new IllegalArgumentException("Withdrawal amount must be positive.");
            }
            if (amount > balance) {
                throw new InsufficientFundsException("Insufficient funds. Available balance: " + balance);
            }
            balance -= amount;
            transactionHistory.add("Withdrew: " + amount);
        }

        public double getBalance() {
            return balance;
        }

        public void printTransactionHistory() {
            System.out.println("\nTransaction History for " + accountNumber + " (" + holderName + "):");
            for (String entry : transactionHistory) {
                System.out.println("  - " + entry);
            }
        }
    }

    static class SavingsAccount extends Account {
        private double interestRate;

        public SavingsAccount(String accountNumber, String holderName, double initialBalance, double interestRate) {
            super(accountNumber, holderName, initialBalance);
            this.interestRate = interestRate;
        }

        public void applyAnnualInterest() {
            double interest = balance * interestRate;
            balance += interest;
            transactionHistory.add("Interest applied: " + interest);
        }
    }

    static class Bank {
        private Map<String, Account> accounts = new HashMap<>();

        public void openAccount(String accNum, String name, double initialBalance, boolean isSavings, double interestRate) {
            if (accounts.containsKey(accNum)) {
                throw new IllegalArgumentException("Account number already exists.");
            }
            Account acc = isSavings
                    ? new SavingsAccount(accNum, name, initialBalance, interestRate)
                    : new Account(accNum, name, initialBalance);
            accounts.put(accNum, acc);
            System.out.println("Account " + accNum + " opened successfully for " + name + ".");
        }

        public Account getAccount(String accNum) {
            Account acc = accounts.get(accNum);
            if (acc == null) {
                throw new IllegalArgumentException("Account not found: " + accNum);
            }
            return acc;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        boolean running = true;

        
        System.out.println("          Basic Banking System");
        

        while (running) {
            System.out.println("\nMenu:");
            System.out.println("1. Open Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Balance");
            System.out.println("5. View Transaction History");
            System.out.println("6. Apply Annual Interest (Savings only)");
            System.out.println("7. Exit");
            System.out.print("Enter your choice (1-7): ");

            try {
                int choice = Integer.parseInt(sc.nextLine().trim());

                switch (choice) {
                    case 1: {
                        System.out.print("Enter account number: ");
                        String accNum = sc.nextLine().trim();
                        System.out.print("Enter account holder name: ");
                        String name = sc.nextLine().trim();
                        System.out.print("Enter initial deposit amount: ");
                        double initial = Double.parseDouble(sc.nextLine().trim());
                        System.out.print("Is this a Savings account? (yes/no): ");
                        boolean isSavings = sc.nextLine().trim().equalsIgnoreCase("yes");
                        double interestRate = 0;
                        if (isSavings) {
                            System.out.print("Enter annual interest rate (e.g., 0.04 for 4%): ");
                            interestRate = Double.parseDouble(sc.nextLine().trim());
                        }
                        bank.openAccount(accNum, name, initial, isSavings, interestRate);
                        break;
                    }
                    case 2: {
                        System.out.print("Enter account number: ");
                        String accNum = sc.nextLine().trim();
                        System.out.print("Enter deposit amount: ");
                        double amount = Double.parseDouble(sc.nextLine().trim());
                        bank.getAccount(accNum).deposit(amount);
                        System.out.println("Deposit successful. New balance: " + bank.getAccount(accNum).getBalance());
                        break;
                    }
                    case 3: {
                        System.out.print("Enter account number: ");
                        String accNum = sc.nextLine().trim();
                        System.out.print("Enter withdrawal amount: ");
                        double amount = Double.parseDouble(sc.nextLine().trim());
                        try {
                            bank.getAccount(accNum).withdraw(amount);
                            System.out.println("Withdrawal successful. New balance: " + bank.getAccount(accNum).getBalance());
                        } catch (InsufficientFundsException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;
                    }
                    case 4: {
                        System.out.print("Enter account number: ");
                        String accNum = sc.nextLine().trim();
                        System.out.println("Current balance: " + bank.getAccount(accNum).getBalance());
                        break;
                    }
                    case 5: {
                        System.out.print("Enter account number: ");
                        String accNum = sc.nextLine().trim();
                        bank.getAccount(accNum).printTransactionHistory();
                        break;
                    }
                    case 6: {
                        System.out.print("Enter account number: ");
                        String accNum = sc.nextLine().trim();
                        Account acc = bank.getAccount(accNum);
                        if (acc instanceof SavingsAccount) {
                            ((SavingsAccount) acc).applyAnnualInterest();
                            System.out.println("Interest applied. New balance: " + acc.getBalance());
                        } else {
                            System.out.println("This account is not a Savings account.");
                        }
                        break;
                    }
                    case 7:
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid choice! Please select between 1 and 7.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }

        System.out.println("\nThank you for using the Basic Banking System!");
        sc.close();
    }
}
