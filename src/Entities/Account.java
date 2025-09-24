package Entities;

public class Account {
    private int number;
    private Customer customer;
    private double balance;

    public Account(int number, Customer customer) {
        this.number = number;
        this.customer = customer;
        this.balance = 0;
    }

    public int getNumber() {
        return number;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Invalid amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful!");
        }
    }

    public void transfer(Account target, double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance for transfer!");
        } else {
            balance -= amount;
            target.deposit(amount);
            System.out.println("Transfer successful!");
        }
    }

    @Override
    public String toString() {
        return "Account: " + number + " | " + customer + " | Balance: $" + balance;
    }
}
