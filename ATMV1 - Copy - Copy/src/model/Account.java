package model;

/* ENCAPSULATION (OOP): Private balance field can only be modified through methods
   This ensures all balance changes go through proper validation */
/* SINGLE RESPONSIBILITY PRINCIPLE (SOLID): Account only manages account data and operations */
public class Account {
    private String username; // Unique identifier for the account
    private double balance;  // Current balance in the account

    /* ENCAPSULATION (OOP): Constructor initializes private fields */
    public Account(String username, double balance) {
        this.username = username;
        this.balance = balance;
    }

    /* ENCAPSULATION (OOP): Read-only access to account properties */
    public String getUsername() {
        return username;
    }

    public double getBalance() {
        return balance;
    }

    /* ENCAPSULATION (OOP): Balance changes only happen through controlled methods
       This method validates the amount before modifying private balance field */
    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount; // Deduct from balance
            return true; // Success
        }
        return false; // Insufficient funds or invalid amount
    }

    /* ENCAPSULATION (OOP): Another controlled way to modify balance
       All balance updates go through validation here */
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount; // Add to balance
        }
    }

    /* ENCAPSULATION (OOP): Transfer uses existing withdraw() and deposit() methods
       This ensures consistent validation for all balance changes */
    public boolean transfer(Account toAccount, double amount) {
        if (this.withdraw(amount)) { // First, withdraw from this account
            toAccount.deposit(amount); // Then, deposit to the target account
            return true; // Success
        }
        return false; // Transfer failed
    }
}