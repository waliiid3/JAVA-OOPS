package com.javaoops.encapsulation;

/*
 * ENCAPSULATION
 *
 * Encapsulation means keeping data and the methods that work on it together,
 * while controlling direct access to the data.
 *
 * We make balance private so outside code cannot change it directly.
 * Public methods provide safe ways to read or update the balance.
 */
class BankAccount {
    private double balance;

    BankAccount(double openingBalance) {
        if (openingBalance >= 0) {
            balance = openingBalance;
        }
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Deposit must be positive.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Not enough balance.");
        } else {
            balance -= amount;
        }
    }
}

public class EncapsulationDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000);
        account.deposit(500);
        account.withdraw(200);
        System.out.println("Balance: " + account.getBalance());
    }
}
