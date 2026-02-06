import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import model.Account;

/**
 * Unit Test for Account class
 * Tests account balance operations
 */
public class AccountTest {
    
    private Account account;
    
    @Before
    public void setUp() {
        account = new Account("user1", 100.0);
    }
    
    /**
     * Test: Account should be created with correct balance
     */
    @Test
    public void testAccountCreation() {
        assertEquals("Initial balance should be 100.0", 100.0, account.getBalance(), 0.01);
        assertEquals("Username should match", "user1", account.getUsername());
    }
    
    /**
     * Test: Deposit should increase balance
     */
    @Test
    public void testDeposit() {
        account.deposit(50.0);
        assertEquals("Balance should be 150.0 after depositing 50.0", 150.0, account.getBalance(), 0.01);
    }
    
    /**
     * Test: Deposit with negative amount should not work
     */
    @Test
    public void testDepositNegativeAmount() {
        account.deposit(-50.0);
        assertEquals("Balance should remain 100.0 with negative deposit", 100.0, account.getBalance(), 0.01);
    }
    
    /**
     * Test: Withdraw should decrease balance
     */
    @Test
    public void testWithdraw() {
        boolean success = account.withdraw(30.0);
        assertTrue("Withdrawal should succeed", success);
        assertEquals("Balance should be 70.0 after withdrawing 30.0", 70.0, account.getBalance(), 0.01);
    }
    
    /**
     * Test: Withdraw should fail if insufficient funds
     */
    @Test
    public void testWithdrawInsufficientFunds() {
        boolean success = account.withdraw(150.0);
        assertFalse("Withdrawal should fail with insufficient funds", success);
        assertEquals("Balance should remain 100.0", 100.0, account.getBalance(), 0.01);
    }
    
    /**
     * Test: Withdraw negative amount should fail
     */
    @Test
    public void testWithdrawNegativeAmount() {
        boolean success = account.withdraw(-50.0);
        assertFalse("Withdrawal of negative amount should fail", success);
        assertEquals("Balance should remain 100.0", 100.0, account.getBalance(), 0.01);
    }
    
    /**
     * Test: Transfer should move funds between accounts
     */
    @Test
    public void testTransfer() {
        Account toAccount = new Account("user2", 50.0);
        boolean success = account.transfer(toAccount, 30.0);
        
        assertTrue("Transfer should succeed", success);
        assertEquals("Source account should have 70.0", 70.0, account.getBalance(), 0.01);
        assertEquals("Target account should have 80.0", 80.0, toAccount.getBalance(), 0.01);
    }
    
    /**
     * Test: Transfer should fail if insufficient funds
     */
    @Test
    public void testTransferInsufficientFunds() {
        Account toAccount = new Account("user2", 50.0);
        boolean success = account.transfer(toAccount, 150.0);
        
        assertFalse("Transfer should fail with insufficient funds", success);
        assertEquals("Source account should remain 100.0", 100.0, account.getBalance(), 0.01);
        assertEquals("Target account should remain 50.0", 50.0, toAccount.getBalance(), 0.01);
    }
}
