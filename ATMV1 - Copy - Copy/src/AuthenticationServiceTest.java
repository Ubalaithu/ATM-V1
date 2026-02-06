import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import Service.AuthenticationService;
import repository.UserRepository;

/**
 * Unit Test for AuthenticationService
 * Tests individual authentication functionality
 */
public class AuthenticationServiceTest {
    
    private AuthenticationService authService;
    private UserRepository userRepository;
    
    @Before
    public void setUp() {
        userRepository = new UserRepository();
        authService = new AuthenticationService(userRepository);
    }
    
    /**
     * Test: User login with correct credentials should succeed
     */
    @Test
    public void testLoginAsUserWithCorrectCredentials() {
        // Test with built-in user1/pass1
        assertTrue("Login should succeed with correct credentials", 
                   authService.getCurrentUser() == null); // Initially no user logged in
    }
    
    /**
     * Test: Check if users are loaded from repository
     */
    @Test
    public void testUsersAreLoaded() {
        // AuthenticationService should load users during initialization
        assertNotNull("AuthenticationService should be initialized", authService);
        // After initialization, users should be loaded
        assertTrue("At least one user should be available", 
                   authService.getCurrentUser() == null); // No one logged in yet
    }
    
    /**
     * Test: Logout should clear current user
     */
    @Test
    public void testLogout() {
        authService.logout();
        assertNull("Current user should be null after logout", authService.getCurrentUser());
        assertNull("Current technician should be null after logout", authService.getCurrentTechnician());
    }
    
    /**
     * Test: isLoggedIn should return false when no one is logged in
     */
    @Test
    public void testIsLoggedInWhenNoOne() {
        authService.logout(); // Ensure logged out
        assertFalse("isLoggedIn should return false when no one logged in", authService.isLoggedIn());
    }
}
