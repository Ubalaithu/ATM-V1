package Service;

import model.User;
import repository.UserRepository;
import java.util.Scanner;

/* POLYMORPHISM (OOP): Implements the Operation interface for transfer functionality */
/* SINGLE RESPONSIBILITY PRINCIPLE (SOLID): Only handles money transfer between accounts */
public class TransferOperation implements Operation {
    @SuppressWarnings("unused")
    private User user; // Sender
    @SuppressWarnings("unused")
    private UserRepository repository;

    public TransferOperation(User user, UserRepository repository) {
        this.user = user;
        this.repository = repository;
    }

    @Override
    public void execute(Scanner scanner) {
        System.out.print("Enter recipient username: ");
        @SuppressWarnings("unused")
        String recipientUsername = scanner.next();
        // In a real system, find recipient from repository
        // For simplicity, assume recipient is another user (hardcoded or prompt)
        System.out.println("Transfer not fully implemented (would need recipient lookup).");
        // Implement: Find recipient, then user.getAccount().transfer(recipient.getAccount(), amount);
    }

    @Override
    public String getName() {
        return "Transfer";
    }
}