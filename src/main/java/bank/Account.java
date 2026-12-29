package bank;

/** A bank account. Amounts are in paise (1 rupee = 100 paise) so there is no rounding. */
public class Account {
    private final String owner;
    private long balance;

    public Account(String owner, long openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("opening balance cannot be negative");
        }
        this.owner = owner;
        this.balance = openingBalance;
    }

    public String getOwner() {
        return owner;
    }

    public long getBalance() {
        return balance;
    }

    public void deposit(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("deposit must be positive");
        }
        balance += amount;
    }

    public void withdraw(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("withdrawal must be positive");
        }
        if (amount > balance) {
            throw new InsufficientFundsException(owner, amount, balance);
        }
        balance -= amount;
    }
}
