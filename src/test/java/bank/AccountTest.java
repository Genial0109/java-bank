package bank;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class AccountTest {
    @Test
    void depositAddsToBalance() {
        Account a = new Account("asha", 1000);
        a.deposit(500);
        assertEquals(1500, a.getBalance());
    }
}
