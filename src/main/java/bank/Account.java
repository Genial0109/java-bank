package bank;

/** A bank account. Amounts are in paise (1 rupee = 100 paise) so there is no rounding. */
public class Account {
    private final String holderName;
    private long balancePaise;

    public Account(String holderName, long openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("opening balance cannot be negative");
        }
        this.holderName = holderName;
        this.balancePaise = openingBalance;
    }

    public String getOwner() {
        return holderName;
    }

    public long getBalance() {
        return balancePaise;
    }

    public void deposit(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("deposit must be positive");
        }
        balancePaise += amount;
    }

    public void withdraw(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("withdrawal must be positive");
        }
        balancePaise -= amount;
    }
}
