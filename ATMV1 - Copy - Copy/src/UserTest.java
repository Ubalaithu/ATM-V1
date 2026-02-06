import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import model.User;
import model.Account;

/**
 * Unit Test for User class
 * Tests user authentication and account management
 */
public class UserTest {
    
    private User user;
    private Account account;
    
    @Before
    public void setUp() {
        account = new Account("user1", 100.0);
        user = new User("user1", "pass1", account);
    }
    
    /**
     * Test: User should be created with correct username
     */
    @Test
    public void testUserCreation() {
        assertEquals("Username should match", "user1", user.getUsername());
        assertNotNull("Account should not be null", user.getAccount());
    }
    
    /**
     * Test: Authentication with correct password should return true
     */
    @Test
    public void testAuthenticateWithCorrectPassword() {
        assertTrue("Authentication should succeed with correct password", 
                   user.authenticate("pass1"));
    }
    
    /**
     * Test: Authentication with incorrect password should return false
     */
    @Test
    public void testAuthenticateWithIncorrectPassword() {
        assertFalse("Authentication should fail with incorrect password", 
                    user.authenticate("wrongpass"));
    }
    
    /**
     * Test: Authentication is case-sensitive
     */
    @Test
    public void testAuthenticationIsCaseSensitive() {
        assertFalse("Authentication should be case-sensitive", 
                    user.authenticate("Pass1"));
    }
    
    /**
     * Test: User should return correct password
     */
    @Test
    public void testGetPassword() {
        assertEquals("Password should match", "pass1", user.getPassword());
    }
}
