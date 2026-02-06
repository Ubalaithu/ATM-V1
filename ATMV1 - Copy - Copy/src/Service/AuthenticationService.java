package Service;

import repository.UserRepository;
import model.User;
import model.Technician;
import java.util.List;
import java.util.Scanner;

/* SINGLE RESPONSIBILITY PRINCIPLE (SOLID): This class only handles authentication/login logic */
/* ENCAPSULATION (OOP): Private fields protect the current session state */
/* DEPENDENCY INJECTION (SOLID): UserRepository is injected, not created inside */
public class AuthenticationService {
    @SuppressWarnings("unused")
    private UserRepository userRepository;  // Repository to load users/technicians from JSON
    private List<User> users;               // Loaded users
    private List<Technician> technicians;   // Loaded technicians
    private User currentUser;               // Currently logged-in user (null if none)
    private Technician currentTechnician;   // Currently logged-in technician

    /* DEPENDENCY INJECTION (SOLID): Constructor receives UserRepository as a parameter
       instead of creating it internally - promotes loose coupling */
    public AuthenticationService(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.users = userRepository.loadUsers();          // Load users on initialization
        this.technicians = userRepository.loadTechnicians(); // Load technicians on initialization
    }

    // Login specifically as User (prompts for credentials and authenticates only users)
    public boolean loginAsUser(Scanner scanner) {
        System.out.print("Enter username: ");
        String username = scanner.next().trim();
        System.out.print("Enter password: ");
        String password = scanner.next().trim();

        for (User user : users) {
            if (user.getUsername().equals(username) && user.authenticate(password)) {
                currentUser = user;
                System.out.println("Logged in as User: " + username);
                return true;
            }
        }
        return false; // Failed
    }

    // Login specifically as Technician (prompts for credentials and authenticates only technicians)
    public boolean loginAsTechnician(Scanner scanner) {
        System.out.print("Enter username: ");
        String username = scanner.next().trim();
        System.out.print("Enter password: ");
        String password = scanner.next().trim();

        for (Technician tech : technicians) {
            if (tech.getUsername().equals(username) && tech.authenticate(password)) {
                currentTechnician = tech;
                System.out.println("Logged in as Technician: " + username);
                return true;
            }
        }
        return false; // Failed
    }

    // Logout method: Clears current session
    public void logout() {
        currentUser = null;
        currentTechnician = null;
        System.out.println("Logged out successfully.");
    }

    // Getters for current session
    public User getCurrentUser() {
        return currentUser;
    }

    public Technician getCurrentTechnician() {
        return currentTechnician;
    }

    // Check if someone is logged in
    public boolean isLoggedIn() {
        return currentUser != null || currentTechnician != null;
    }
}