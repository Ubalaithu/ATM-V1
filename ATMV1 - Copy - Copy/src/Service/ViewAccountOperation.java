package Service;

import model.User;
import java.util.Scanner;

/* POLYMORPHISM (OOP): Implements the Operation interface */
/* SINGLE RESPONSIBILITY PRINCIPLE (SOLID): Only displays account information */
/* ENCAPSULATION (OOP): Uses null check to handle both user and technician views */
public class ViewAccountOperation implements Operation {
    private User user; // For users, show their account; for technicians, could show system info

    // Constructor
    public ViewAccountOperation(User user) {
        this.user = user;
    }

    @Override
    public void execute(Scanner scanner) {
        if (user != null) {
            System.out.println("Account Balance: " + user.getAccount().getBalance());
        } else {
            System.out.println("Viewing system information (placeholder for technicians).");
        }
    }

    @Override
    public String getName() {
        return "View Account";
    }
}