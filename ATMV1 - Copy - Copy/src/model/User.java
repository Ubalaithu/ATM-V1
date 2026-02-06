package model;

/* ENCAPSULATION (OOP): Private fields hide user data - can only be accessed through public methods */
/* SINGLE RESPONSIBILITY PRINCIPLE (SOLID): This class only represents a user entity with basic properties */
public class User {
    private String username; // User's login name
    private String password; // User's password (plain text for simplicity)
    private Account account; // Associated account for transactions

    /* ENCAPSULATION (OOP): Constructor initializes all private fields */
    public User(String username, String password, Account account) {
        this.username = username;
        this.password = password;
        this.account = account;
    }

    /* ENCAPSULATION (OOP): Getters provide read-only access to private fields */
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public Account getAccount() {
        return account;
    }

    /* ENCAPSULATION (OOP): Behavior (authentication) is encapsulated as a method
       External code doesn't directly access the password, but calls this method instead */
    public boolean authenticate(String password) {
        return this.password.equals(password);
    }
}