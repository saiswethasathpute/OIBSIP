import java.util.HashMap;
import java.util.Map;

public class Bank {
    private final String bankName;
    private final Map<String, Account> accounts;

    public Bank(String bankName) {
        this.bankName = bankName;
        this.accounts = new HashMap<>();
        seedDemoAccounts();
    }

    private void seedDemoAccounts() {
        addAccount(new Account("user101", "Aarav Sharma", "1234", 15000.00));
        addAccount(new Account("user102", "Priya Verma", "5678", 25000.00));
        addAccount(new Account("user103", "Rohan Kulkarni", "9999", 8500.00));
    }

    public void addAccount(Account account) {
        accounts.put(account.getUserId(), account);
    }

    public Account authenticate(String userId, String pin) {
        Account account = accounts.get(userId);
        if (account != null && account.validatePin(pin)) {
            return account;
        }
        return null;
    }

    public Account findAccount(String userId) {
        return accounts.get(userId);
    }

    public String getBankName() {
        return bankName;
    }
}
