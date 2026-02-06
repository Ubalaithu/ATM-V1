package Service;

import model.User;
import model.Technician;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/* SINGLE RESPONSIBILITY PRINCIPLE (SOLID): This class only handles ATM menu display and operation selection */
/* POLYMORPHISM (OOP): Uses Operation interface, so any class implementing Operation can be added to menu */
/* DEPENDENCY INJECTION (SOLID): AuthenticationService is injected, not created here */
public class ATMService {
    private AuthenticationService authService;  // Reference to auth service for session management

    /* DEPENDENCY INJECTION (SOLID): Constructor receives AuthenticationService as parameter */
    public ATMService(AuthenticationService authService) {
        this.authService = authService;
    }

    /* POLYMORPHISM (OOP): This method uses the Operation interface (common type)
       Different implementations (Withdraw, Deposit, etc.) are treated the same way */
    private List<Operation> buildOperationsForCurrent() {
        List<Operation> operations = new ArrayList<>();
        User currentUser = authService.getCurrentUser();
        if (currentUser != null) {
            operations.add(new WithdrawOperation(currentUser, new repository.UserRepository()));
            operations.add(new TransferOperation(currentUser, new repository.UserRepository()));
            operations.add(new DepositOperation(currentUser, new repository.UserRepository()));
            operations.add(new ViewAccountOperation(currentUser));
            return operations;
        }

        Technician tech = authService.getCurrentTechnician();
        if (tech != null) {
            operations.add(new MaintenanceOperation());
            operations.add(new ViewAccountOperation(null));
        }
        return operations;
    }

    // Method to show the menu based on logged-in role
    public void showMenu(Scanner scanner) {
        while (authService.isLoggedIn()) {
            // If a technician is logged in, run the dedicated technician menu directly
            Technician tech = authService.getCurrentTechnician();
            if (tech != null) {
                new MaintenanceOperation().execute(scanner);
                // After technician finishes maintenance menu, log them out and return
                authService.logout();
                break;
            }

            List<Operation> operations = buildOperationsForCurrent();
            System.out.println("\nATM Menu:");
            for (int i = 0; i < operations.size(); i++) {
                System.out.println((i + 1) + ". " + operations.get(i).getName());
            }
            System.out.println((operations.size() + 1) + ". Logout");
            System.out.print("Choose an option: ");

            int choice = -1;
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
            } else {
                try {
                    choice = Integer.parseInt(scanner.next().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number.");
                    continue;
                }
            }

            if (choice >= 1 && choice <= operations.size()) {
                operations.get(choice - 1).execute(scanner);
            } else if (choice == operations.size() + 1) {
                authService.logout();
            } else {
                System.out.println("Invalid option. Try again.");
            }
        }
    }
}