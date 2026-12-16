import java.util.List;
import java.util.Scanner;

public class ATM {
    private final Bank bank;
    private final Scanner scanner;
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    public ATM(Bank bank) {
        this.bank = bank;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("==========================================");
        System.out.println("      WELCOME TO " + bank.getBankName().toUpperCase() + " ATM");
        System.out.println("==========================================");
        System.out.println("(Demo Credentials -> ID: user101 | PIN: 1234)");
        System.out.println("(Recipient Demo   -> ID: user102 | PIN: 5678)");

        Account currentUser = login();
        if (currentUser == null) {
            System.out.println("\nMaximum login attempts exceeded. Card blocked for security. Exiting...");
            scanner.close();
            return;
        }

        System.out.println("\nLogin successful! Welcome, " + currentUser.getHolderName() + ".");
        showMenu(currentUser);
        scanner.close();
    }

    private Account login() {
        int attempts = 0;
        while (attempts < MAX_LOGIN_ATTEMPTS) {
            System.out.print("\nEnter User ID: ");
            String userId = scanner.nextLine().trim();

            System.out.print("Enter PIN: ");
            String pin = scanner.nextLine().trim();

            Account authenticated = bank.authenticate(userId, pin);
            if (authenticated != null) {
                return authenticated;
            }

            attempts++;
            int remaining = MAX_LOGIN_ATTEMPTS - attempts;
            if (remaining > 0) {
                System.out.println("Invalid User ID or PIN. Attempts remaining: " + remaining);
            }
        }
        return null;
    }

    private void showMenu(Account account) {
        boolean running = true;

        while (running) {
            System.out.println("\n==========================================");
            System.out.printf(" Current Balance: Rs. %.2f%n", account.getBalance());
            System.out.println("------------------------------------------");
            System.out.println(" 1. Transaction History");
            System.out.println(" 2. Withdraw");
            System.out.println(" 3. Deposit");
            System.out.println(" 4. Transfer");
            System.out.println(" 5. Quit");
            System.out.println("==========================================");
            System.out.print("Choose an option (1-5): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleTransactionHistory(account);
                    break;
                case "2":
                    handleWithdraw(account);
                    break;
                case "3":
                    handleDeposit(account);
                    break;
                case "4":
                    handleTransfer(account);
                    break;
                case "5":
                    System.out.println("\nThank you for banking with " + bank.getBankName() + ". Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please enter a number between 1 and 5.");
            }
        }
    }

    private void handleTransactionHistory(Account account) {
        System.out.println("\n--- Transaction History for " + account.getHolderName() + " (" + account.getUserId() + ") ---");
        List<Transaction> history = account.getTransactionHistory();
        if (history.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        for (Transaction tx : history) {
            System.out.println(tx);
        }
    }

    private void handleWithdraw(Account account) {
        double amount = promptAmount("Enter amount to withdraw: Rs. ");
        if (amount <= 0) return;

        if (account.withdraw(amount)) {
            System.out.printf("Withdrawal successful! Rs. %.2f dispensed.%n", amount);
            System.out.printf("Updated Balance: Rs. %.2f%n", account.getBalance());
        } else {
            System.out.println("Insufficient Funds! Withdrawal declined.");
        }
    }

    private void handleDeposit(Account account) {
        double amount = promptAmount("Enter amount to deposit: Rs. ");
        if (amount <= 0) return;

        account.deposit(amount);
        System.out.printf("Deposit successful! Rs. %.2f added.%n", amount);
        System.out.printf("Updated Balance: Rs. %.2f%n", account.getBalance());
    }

    private void handleTransfer(Account account) {
        System.out.print("Enter Recipient User ID: ");
        String recipientId = scanner.nextLine().trim();

        if (recipientId.equals(account.getUserId())) {
            System.out.println("Cannot transfer funds to your own account.");
            return;
        }

        Account recipient = bank.findAccount(recipientId);
        if (recipient == null) {
            System.out.println("Recipient account '" + recipientId + "' not found.");
            return;
        }

        double amount = promptAmount("Enter amount to transfer to " + recipient.getHolderName() + ": Rs. ");
        if (amount <= 0) return;

        if (account.transferTo(recipient, amount)) {
            System.out.printf("Transfer successful! Rs. %.2f sent to %s (%s).%n",
                    amount, recipient.getHolderName(), recipient.getUserId());
            System.out.printf("Updated Balance: Rs. %.2f%n", account.getBalance());
        } else {
            System.out.println("Insufficient Funds! Transfer declined.");
        }
    }

    private double promptAmount(String message) {
        System.out.print(message);
        String raw = scanner.nextLine().trim();
        try {
            double amount = Double.parseDouble(raw);
            if (amount <= 0) {
                System.out.println("Amount must be greater than zero.");
                return -1;
            }
            return amount;
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount entered. Please enter a numeric value.");
            return -1;
        }
    }
}
