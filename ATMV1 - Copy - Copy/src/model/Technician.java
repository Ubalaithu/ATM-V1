package model;

/* ENCAPSULATION (OOP): Private fields protect technician data */
/* SINGLE RESPONSIBILITY PRINCIPLE (SOLID): Represents a technician entity */
public class Technician {
    private String username; // Technician's login name
    private String password; // Technician's password

    /* ENCAPSULATION (OOP): Constructor initializes private fields securely */
    public Technician(String username, String password) {
        this.username = username;
        this.password = password;
    }

    /* ENCAPSULATION (OOP): Getters provide controlled access to data */
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    /* ENCAPSULATION (OOP): Authentication behavior is encapsulated in a method
       Never expose raw password comparison to external code */
    public boolean authenticate(String password) {
        return this.password.equals(password);
    }
}