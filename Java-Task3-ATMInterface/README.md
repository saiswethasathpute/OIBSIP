# ATM Interface (Java OOP)

A console-based ATM simulation designed with Object-Oriented Programming principles in Java for the **Oasis Infobyte (OIBSIP) Java Development Internship — Task 3**.

## Architecture (5-Class OOP Design)
- **`Main.java`**: Application entry point initializing the `Bank` and `ATM` instances.
- **`ATM.java`**: Handles user authentication (3-attempt lockout), console UI, input validation, and menu dispatch.
- **`Bank.java`**: Manages user accounts and credential verification.
- **`Account.java`**: Encapsulates account balance, PIN verification, deposits, withdrawals, transfers, and `ArrayList<Transaction>` history.
- **`Transaction.java`**: Represents timestamped financial ledger entries.

## Demo Credentials
| User ID | PIN | Account Holder | Initial Balance |
| :--- | :--- | :--- | :--- |
| `user101` | `1234` | Aarav Sharma | Rs. 15,000.00 |
| `user102` | `5678` | Priya Verma | Rs. 25,000.00 |
| `user103` | `9999` | Rohan Kulkarni | Rs. 8,500.00 |

## How to Run
1. Compile all source files:
   ```bash
   javac *.java
