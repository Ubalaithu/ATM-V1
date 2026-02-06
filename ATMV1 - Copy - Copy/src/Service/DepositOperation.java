package Service;

import model.User;
import repository.UserRepository;
import java.util.Scanner;

/* POLYMORPHISM (OOP): Implements the Operation interface */
/* SINGLE RESPONSIBILITY PRINCIPLE (SOLID): Only handles deposit logic */
/* ENCAPSULATION (OOP): Private fields protect user and repository data */
public class DepositOperation implements Operation {
    private User user;
    private UserRepository repository;

    public DepositOperation(User user, UserRepository repository) {
        this.user = user;
        this.repository = repository;
    }

    @Override
    public void execute(Scanner scanner) {
        System.out.print("Enter amount to deposit: ");
        double amount = 0;
        try {
            amount = Double.parseDouble(scanner.next().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
            return;
        }
        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }
        user.getAccount().deposit(amount);
        System.out.println("Deposit successful. New balance: " + user.getAccount().getBalance());
        repository.saveAccounts(java.util.List.of(user)); // Save to JSON
        
        // Check if paper is available for receipt
        if (ATMState.hasPaper()) {
            int remaining = ATMState.decrementPaper();
            System.out.println("Receipt printed. Paper remaining: " + remaining);
            if (remaining <= 0) System.out.println("ATM has just run out of paper.");
        } else {
            // Offer email receipt as alternative
            System.out.println("\nATM is out of paper. Would you like to receive the receipt via email? (y/n): ");
            String choice = scanner.next();
            if (choice.equalsIgnoreCase("y")) {
                System.out.println("Receipt sent to your registered email address.");
                System.out.println("Transaction Details:");
                System.out.println("- Type: Deposit");
                System.out.println("- Amount: $" + amount);
                System.out.println("- New Balance: $" + user.getAccount().getBalance());
            } else {
                System.out.println("No receipt provided. Please contact technician to refill paper.");
            }
        }
    }

    @Override
    public String getName() {
        return "Deposit";
    }
}