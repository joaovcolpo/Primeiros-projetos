package Main;

import java.util.Scanner;

import Entities.Account;
import Entities.Bank;
import Entities.Customer;

public class System_banking {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        int accountNumber = 1; // Account counter
        int option;

        do {
            System.out.println("\n==== BANK SYSTEM ====");
            System.out.println("1 - Create account");
            System.out.println("2 - Deposit");
            System.out.println("3 - Withdraw");
            System.out.println("4 - Transfer");
            System.out.println("5 - List accounts");
            System.out.println("6 - Exit");
            System.out.print("Choose an option: ");
            option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1 -> {
                    System.out.print("Customer name: ");
                    String name = sc.nextLine();
                    System.out.print("Customer CPF: ");
                    String cpf = sc.nextLine();
                    Customer customer = new Customer(name, cpf);
                    Account account = new Account(accountNumber++, customer);
                    bank.addAccount(account);
                    System.out.println("Account created successfully!");
                }
                case 2 -> {
                    System.out.print("Account number: ");
                    int num = sc.nextInt();
                    Account account = bank.findAccount(num);
                    if (account != null) {
                        System.out.print("Amount to deposit: ");
                        double amount = sc.nextDouble();
                        account.deposit(amount);
                    } else {
                        System.out.println("Account not found!");
                    }
                }
                case 3 -> {
                    System.out.print("Account number: ");
                    int num = sc.nextInt();
                    Account account = bank.findAccount(num);
                    if (account != null) {
                        System.out.print("Amount to withdraw: ");
                        double amount = sc.nextDouble();
                        account.withdraw(amount);
                    } else {
                        System.out.println("Account not found!");
                    }
                }
                case 4 -> {
                    System.out.print("Origin account number: ");
                    int originNum = sc.nextInt();
                    Account origin = bank.findAccount(originNum);
                    System.out.print("Destination account number: ");
                    int destNum = sc.nextInt();
                    Account destination = bank.findAccount(destNum);

                    if (origin != null && destination != null) {
                        System.out.print("Amount to transfer: ");
                        double amount = sc.nextDouble();
                        origin.transfer(destination, amount);
                    } else {
                        System.out.println("One or both accounts not found!");
                    }
                }
                case 5 -> bank.listAccounts();
                case 6 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid option!");
            }

        } while (option != 6);

        sc.close();
    }
}