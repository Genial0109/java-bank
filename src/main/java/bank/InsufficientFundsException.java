package bank;

/** Thrown when a withdrawal is larger than the balance. */
public class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(String owner, long amount, long balance) {
        super(owner + " cannot withdraw " + amount + " with a balance of " + balance);
    }
}
