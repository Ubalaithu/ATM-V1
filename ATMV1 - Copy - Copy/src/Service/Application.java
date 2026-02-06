package Service;

import repository.UserRepository;
import java.util.Scanner;

/* ENCAPSULATION (OOP): Private fields hide internal state and only expose needed behavior through methods */
/* SINGLE RESPONSIBILITY PRINCIPLE (SOLID): This class only manages application startup and flow */
/* DEPENDENCY INJECTION (SOLID): Dependencies are passed to objects rather than created inside */
public class Application {
    private UserRepository userRepository;  // Repository for data loading
    private AuthenticationService authService;  // Service for login/logout
    private ATMService atmService;  // Service for ATM menus/operations

    /* DEPENDENCY INJECTION (SOLID): Constructor receives all dependencies needed
       This makes the class loosely coupled - easier to test and modify */
    public Application() {
        this.userRepository = new UserRepository();
        this.authService = new AuthenticationService(userRepository);
        this.atmService = new ATMService(authService);
    }

    // Main run method: Handles the application's flow (pre-login menu, login loop, etc.)
    public void run() {
        Scanner scanner = new Scanner(System.in);

        // Main loop: Keep running until user chooses to exit
        while (true) {
            System.out.println("Welcome to the ATM System!");
            System.out.println("1. Login as User");
            System.out.println("2. Login as Technician");
            System.out.println("3. Logout (Exit)");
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

            if (choice == 1) {
                // Attempt login as User
                if (authService.loginAsUser(scanner)) {
                    // If login successful, show ATM menu for User
                    atmService.showMenu(scanner);
                } else {
                    System.out.println("Login failed. Try again.");
                }
            } else if (choice == 2) {
                // Attempt login as Technician
                if (authService.loginAsTechnician(scanner)) {
                    // If login successful, show ATM menu for Technician
                    atmService.showMenu(scanner);
                } else {
                    System.out.println("Login failed. Try again.");
                }
            } else if (choice == 3) {
                System.out.println("Goodbye!");
                break; // Exit the program (acts as "logout" pre-login)
            } else {
                System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }
}