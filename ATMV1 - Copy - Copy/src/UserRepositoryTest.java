import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import repository.UserRepository;
import model.User;
import model.Technician;
import java.util.List;

/**
 * Unit Test for UserRepository
 * Tests data loading from JSON file
 */
public class UserRepositoryTest {
    
    private UserRepository repository;
    
    @Before
    public void setUp() {
        repository = new UserRepository();
    }
    
    /**
     * Test: Repository should load users from JSON
     */
    @Test
    public void testLoadUsers() {
        List<User> users = repository.loadUsers();
        assertNotNull("Users list should not be null", users);
        assertTrue("Should load at least one user", users.size() > 0);
    }
    
    /**
     * Test: Repository should load technicians from JSON
     */
    @Test
    public void testLoadTechnicians() {
        List<Technician> technicians = repository.loadTechnicians();
        assertNotNull("Technicians list should not be null", technicians);
        assertTrue("Should load at least one technician", technicians.size() > 0);
    }
    
    /**
     * Test: user1 should be loaded from JSON
     */
    @Test
    public void testLoadSpecificUser() {
        List<User> users = repository.loadUsers();
        boolean found = false;
        for (User user : users) {
            if (user.getUsername().equals("user1")) {
                found = true;
                assertEquals("user1 password should be pass1", "pass1", user.getPassword());
                assertNotNull("user1 account should not be null", user.getAccount());
                assertTrue("user1 balance should be positive", user.getAccount().getBalance() > 0);
            }
        }
        assertTrue("user1 should be loaded from repository", found);
    }
    
    /**
     * Test: test user should be loaded from JSON
     */
    @Test
    public void testLoadTestUser() {
        List<User> users = repository.loadUsers();
        boolean found = false;
        for (User user : users) {
            if (user.getUsername().equals("test")) {
                found = true;
                assertEquals("test password should be test", "test", user.getPassword());
                assertNotNull("test account should not be null", user.getAccount());
                assertEquals("test balance should be 100.0", 100.0, user.getAccount().getBalance(), 0.01);
            }
        }
        assertTrue("test user should be loaded from repository", found);
    }
    
    /**
     * Test: tech1 technician should be loaded from JSON
     */
    @Test
    public void testLoadSpecificTechnician() {
        List<Technician> technicians = repository.loadTechnicians();
        boolean found = false;
        for (Technician tech : technicians) {
            if (tech.getUsername().equals("tech1")) {
                found = true;
                assertEquals("tech1 password should be pass2", "pass2", tech.getPassword());
            }
        }
        assertTrue("tech1 technician should be loaded from repository", found);
    }
}
