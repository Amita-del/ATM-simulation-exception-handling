public class InsufficientFundsException extends Exception {
    private final double shortfall;

    // Constructor to set both the error message and the exact missing amount
    public InsufficientFundsException(double shortfall, String message) {
        super(message);
        this.shortfall = shortfall;
    }

	public double getShortfall() {
        return shortfall;
    }
}
class ATM {
    private double balance;

    public ATM(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }
        balance += amount;
        System.out.printf("💰 Deposited: $%.2f | New Balance: $%.2f%n", amount, balance);
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (amount > balance) {
            double shortfall = amount - balance;
            throw new InsufficientFundsException(shortfall, "Transaction Declined: Insufficient funds.");
        }
        balance -= amount;
        System.out.printf("💸 Withdrew: $%.2f | Remaining Balance: $%.2f%n", amount, balance);
    }
}