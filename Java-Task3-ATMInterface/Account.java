import java.util.ArrayList;
import java.util.List;

public class Account {
    private final String userId;
    private final String holderName;
    private final String pin;
    private double balance;
    private final List<Transaction> transactionHistory;

    public Account(String userId, String holderName, String pin, double initialBalance) {
        this.userId = userId;
        this.holderName = holderName;
        this.pin = pin;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        this.transactionHistory.add(
                new Transaction("OPENING", initialBalance, initialBalance, "Initial account balance")
        );
    }

    public String getUserId() {
        return userId;
    }

    public String getHolderName() {
        return holderName;
    }

    public boolean validatePin(String inputPin) {
        return this.pin.equals(inputPin);
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    public void deposit(double amount) {
        balance += amount;
        transactionHistory.add(
                new Transaction("DEPOSIT", amount, balance, "Cash deposit")
        );
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        transactionHistory.add(
                new Transaction("WITHDRAWAL", amount, balance, "Cash withdrawal")
        );
        return true;
    }

    public boolean transferTo(Account recipient, double amount) {
        if (amount > balance) {
            return false;
        }
        this.balance -= amount;
        recipient.balance += amount;

        this.transactionHistory.add(
                new Transaction("TRANSFER OUT", amount, this.balance,
                        "Transferred to " + recipient.getUserId() + " (" + recipient.getHolderName() + ")")
        );
        recipient.transactionHistory.add(
                new Transaction("TRANSFER IN", amount, recipient.balance,
                        "Received from " + this.userId + " (" + this.holderName + ")")
        );
        return true;
    }
}
