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

    @Test
    void withdrawMoreThanBalanceIsRefused() {
        Account a = new Account("asha", 1000);
        assertThrows(InsufficientFundsException.class, () -> a.withdraw(5000));
        assertEquals(1000, a.getBalance());
    }

    @Test
    void withdrawWholeBalanceIsAllowed() {
        Account a = new Account("asha", 1000);
        a.withdraw(1000);
        assertEquals(0, a.getBalance());
    }
}
