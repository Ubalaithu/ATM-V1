package Service;

import model.User;
import repository.UserRepository;
import java.util.Scanner;

/* POLYMORPHISM (OOP): Implements the Operation interface, allowing it to be treated as an Operation */
/* SINGLE RESPONSIBILITY PRINCIPLE (SOLID): This class only handles withdraw logic */
/* ENCAPSULATION (OOP): Private fields hide the user and repository details */
public class WithdrawOperation implements Operation {
    private User user; // The user performing the operation
    private UserRepository repository; // For saving changes

    // Constructor
    public WithdrawOperation(User user, UserRepository repository) {
        this.user = user;
        this.repository = repository;
    }

    @Override
    public void execute(Scanner scanner) {
        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();
        
        if (user.getAccount().withdraw(amount)) {
            System.out.println("Withdrawal successful. New balance: " + user.getAccount().getBalance());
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
                    System.out.println("- Type: Withdrawal");
                    System.out.println("- Amount: $" + amount);
                    System.out.println("- New Balance: $" + user.getAccount().getBalance());
                } else {
                    System.out.println("No receipt provided. Please contact technician to refill paper.");
                }
            }
        } else {
            System.out.println("Withdrawal failed. Insufficient funds.");
            System.out.print("Would you like to deposit money into your account? (y/n): ");
            String ans = scanner.next();
            if (ans.equalsIgnoreCase("y")) {
                System.out.print("Enter amount to deposit: ");
                double dep = scanner.nextDouble();
                if (dep > 0) {
                    user.getAccount().deposit(dep);
                    repository.saveAccounts(java.util.List.of(user));
                    System.out.println("Deposit successful. New balance: " + user.getAccount().getBalance());
                } else {
                    System.out.println("Invalid deposit amount.");
                }
            }
        }
    }

    @Override
    public String getName() {
        return "Withdraw";
    }
}