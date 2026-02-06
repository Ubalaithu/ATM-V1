import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import Service.AuthenticationService;
import Service.ATMService;
import repository.UserRepository;
import model.User;
import java.util.Scanner;
import java.io.ByteArrayInputStream;

/**
 * Integration Test for ATM System
 * Tests complete workflows from login to operations
 */
public class ATMSystemIntegrationTest {
    
    private AuthenticationService authService;
    @SuppressWarnings("unused")
    private ATMService atmService;
    private UserRepository userRepository;
    
    @Before
    public void setUp() {
        userRepository = new UserRepository();
        authService = new AuthenticationService(userRepository);
        atmService = new ATMService(authService);
    }
    
    /**
     * Integration Test: User login with user1/pass1 should succeed
     */
    @Test
    public void testUserLoginWithValidCredentials() {
        String input = "user1\npass1\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        Scanner scanner = new Scanner(System.in);
        
        boolean loginSuccess = authService.loginAsUser(scanner);
        
        assertTrue("Login should succeed with valid credentials", loginSuccess);
        assertNotNull("Current user should not be null after login", authService.getCurrentUser());
        assertEquals("Current user should be user1", "user1", authService.getCurrentUser().getUsername());
        assertTrue("isLoggedIn should return true", authService.isLoggedIn());
    }
    
    /**
     * Integration Test: User login with test/test should succeed
     */
    @Test
    public void testUserLoginWithTestAccount() {
        String input = "test\ntest\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        Scanner scanner = new Scanner(System.in);
        
        boolean loginSuccess = authService.loginAsUser(scanner);
        
        assertTrue("Login should succeed with test account", loginSuccess);
        assertNotNull("Current user should not be null", authService.getCurrentUser());
        assertEquals("Current user should be test", "test", authService.getCurrentUser().getUsername());
    }
    
    /**
     * Integration Test: User login with invalid credentials should fail
     */
    @Test
    public void testUserLoginWithInvalidCredentials() {
        String input = "user1\nwrongpassword\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        Scanner scanner = new Scanner(System.in);
        
        boolean loginSuccess = authService.loginAsUser(scanner);
        
        assertFalse("Login should fail with invalid credentials", loginSuccess);
        assertNull("Current user should be null after failed login", authService.getCurrentUser());
    }
    
    /**
     * Integration Test: Technician login with tech1/pass2 should succeed
     */
    @Test
    public void testTechnicianLoginWithValidCredentials() {
        String input = "tech1\npass2\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        Scanner scanner = new Scanner(System.in);
        
        boolean loginSuccess = authService.loginAsTechnician(scanner);
        
        assertTrue("Technician login should succeed", loginSuccess);
        assertNotNull("Current technician should not be null", authService.getCurrentTechnician());
        assertEquals("Current technician should be tech1", "tech1", authService.getCurrentTechnician().getUsername());
    }
    
    /**
     * Integration Test: Login and logout flow
     */
    @Test
    public void testLoginAndLogoutFlow() {
        // Login as user1
        String input = "user1\npass1\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        Scanner scanner = new Scanner(System.in);
        
        boolean loginSuccess = authService.loginAsUser(scanner);
        assertTrue("Login should succeed", loginSuccess);
        assertTrue("Should be logged in", authService.isLoggedIn());
        
        // Logout
        authService.logout();
        assertNull("Current user should be null after logout", authService.getCurrentUser());
        assertFalse("Should not be logged in after logout", authService.isLoggedIn());
    }
    
    /**
     * Integration Test: Check user balance after login
     */
    @Test
    public void testCheckUserBalanceAfterLogin() {
        String input = "test\ntest\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        Scanner scanner = new Scanner(System.in);
        
        boolean loginSuccess = authService.loginAsUser(scanner);
        
        assertTrue("Login should succeed", loginSuccess);
        User currentUser = authService.getCurrentUser();
        assertNotNull("Current user should not be null", currentUser);
        assertEquals("test user balance should be 100.0", 100.0, currentUser.getAccount().getBalance(), 0.01);
    }
    
    /**
     * Integration Test: User can deposit after login
     */
    @Test
    public void testDepositAfterLogin() {
        String input = "user1\npass1\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        Scanner scanner = new Scanner(System.in);
        
        boolean loginSuccess = authService.loginAsUser(scanner);
        assertTrue("Login should succeed", loginSuccess);
        
        User currentUser = authService.getCurrentUser();
        double initialBalance = currentUser.getAccount().getBalance();
        
        currentUser.getAccount().deposit(50.0);
        
        assertEquals("Balance should increase by 50.0", initialBalance + 50.0, currentUser.getAccount().getBalance(), 0.01);
    }
    
    /**
     * Integration Test: User can withdraw after login
     */
    @Test
    public void testWithdrawAfterLogin() {
        String input = "user1\npass1\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        Scanner scanner = new Scanner(System.in);
        
        boolean loginSuccess = authService.loginAsUser(scanner);
        assertTrue("Login should succeed", loginSuccess);
        
        User currentUser = authService.getCurrentUser();
        double initialBalance = currentUser.getAccount().getBalance();
        
        boolean withdrawSuccess = currentUser.getAccount().withdraw(10.0);
        
        assertTrue("Withdrawal should succeed", withdrawSuccess);
        assertEquals("Balance should decrease by 10.0", initialBalance - 10.0, currentUser.getAccount().getBalance(), 0.01);
    }
    
    /**
     * Integration Test: Different users have different accounts
     */
    @Test
    public void testMultipleUsersHaveSeparateAccounts() {
        // Login as user1
        String input1 = "user1\npass1\n";
        System.setIn(new ByteArrayInputStream(input1.getBytes()));
        Scanner scanner1 = new Scanner(System.in);
        authService.loginAsUser(scanner1);
        User user1 = authService.getCurrentUser();
        double user1Balance = user1.getAccount().getBalance();
        
        // Logout
        authService.logout();
        
        // Login as test
        String input2 = "test\ntest\n";
        System.setIn(new ByteArrayInputStream(input2.getBytes()));
        Scanner scanner2 = new Scanner(System.in);
        authService.loginAsUser(scanner2);
        User testUser = authService.getCurrentUser();
        double testBalance = testUser.getAccount().getBalance();
        
        // Balances should be different
        assertNotEquals("Different users should have different balances", user1Balance, testBalance, 0.01);
    }
}
