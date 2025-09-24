package Entities;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private List<Account> accounts;

    public Bank() {
        accounts = new ArrayList<>();
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public Account findAccount(int number) {
        for (Account c : accounts) {
            if (c.getNumber() == number) {
                return c;
            }
        }
        return null;
    }

    public void listAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts registered.");
        } else {
            System.out.println("--- Bank Accounts ---");
            for (Account c : accounts) {
                System.out.println(c);
            }
        }
    }
}
