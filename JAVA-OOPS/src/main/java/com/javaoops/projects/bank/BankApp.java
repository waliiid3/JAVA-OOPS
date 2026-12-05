package com.javaoops.projects.bank;

import java.util.Scanner;

/*
 * MINI PROJECT 1: BANK ACCOUNT
 *
 * Concepts used:
 * - Class and object
 * - Constructor
 * - Encapsulation (private balance)
 * - Methods and input validation
 *
 * Try adding: account holder name, transfer money, or transaction history.
 */
class Account {
    private final String accountHolder;
    private double balance;

    Account(String accountHolder, double openingBalance) {
        this.accountHolder = accountHolder;
        this.balance = Math.max(0, openingBalance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Enter an amount greater than zero.");
            return;
        }
        balance += amount;
        System.out.println("Deposit successful.");
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Enter an amount greater than zero.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        }
    }

    public void showDetails() {
        System.out.println("Account holder: " + accountHolder);
        System.out.printf("Balance: %.2f%n", balance);
    }
}

public class BankApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Account account = new Account("Alex", 1000);

        while (true) {
            System.out.println("\n1. Deposit  2. Withdraw  3. Balance  4. Exit");
            System.out.print("Choose: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a number.");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Deposit amount: ");
                    account.deposit(scanner.nextDouble());
                    break;
                case 2:
                    System.out.print("Withdrawal amount: ");
                    account.withdraw(scanner.nextDouble());
                    break;
                case 3:
                    account.showDetails();
                    break;
                case 4:
                    System.out.println("Thank you for using the bank app.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
