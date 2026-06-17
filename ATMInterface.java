import java.util.Scanner;

/**
 * ╔══════════════════════════════════════════╗
 *  ATM INTERFACE
 *  Java Console Application | DecodeLabs Project 3
 * ╚══════════════════════════════════════════╝
 *
 * OOP Design:
 *  - BankAccount: Encapsulates balance, account number, and PIN validation.
 *  - ATM: Controls the user interface, takes input, and coordinates with BankAccount.
 *  - ATMInterface: Main driver class.
 */

// ── Bank Account Class ──────────────────────────────────────────────────────
class BankAccount {
    private final String accountNumber;
    private final String pin;
    private double balance;

    public BankAccount(String accountNumber, String pin, double initialBalance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = Math.max(0.0, initialBalance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public boolean validatePIN(String inputPin) {
        return this.pin.equals(inputPin);
    }

    /**
     * Deposits money into the account.
     * @param amount the amount to deposit
     * @return true if successful, false otherwise
     */
    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }

    /**
     * Withdraws money from the account.
     * @param amount the amount to withdraw
     * @return true if successful, false if insufficient funds or invalid amount
     */
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false;
        }
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }
}

// ── ATM Class ───────────────────────────────────────────────────────────────
class ATM {
    private final BankAccount account;
    private final Scanner scanner;

    public ATM(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Starts the ATM interface.
     */
    public void start() {
        printHeader();

        // Simple PIN Authentication for realism
        System.out.print("  🔒 Please enter your 4-digit PIN: ");
        String enteredPIN = scanner.nextLine().trim();

        if (!account.validatePIN(enteredPIN)) {
            System.out.println("\n  ❌ Invalid PIN! Access Denied. Goodbye.");
            return;
        }

        System.out.println("\n  ✅ Access Granted!");
        boolean exit = false;

        while (!exit) {
            printMenu();
            int choice = getChoice();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    handleDeposit();
                    break;
                case 3:
                    handleWithdrawal();
                    break;
                case 4:
                    System.out.println("\n  Thank you for using our ATM. Please take your card. Goodbye! 👋\n");
                    exit = true;
                    break;
                default:
                    System.out.println("  ⚠️ Invalid choice. Please select from the menu.");
            }
            if (!exit) {
                System.out.print("\n  Press Enter to continue...");
                scanner.nextLine();
            }
        }
    }

    private void printHeader() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════════════╗");
        System.out.println("  ║              🏪  WELCOME TO THE ATM  🏪      ║");
        System.out.println("  ║──────────────────────────────────────────────║");
        System.out.println("  ║  Insert Card / Enter Credentials to Proceed ║");
        System.out.println("  ╚══════════════════════════════════════════════╝");
        System.out.println();
    }

    private void printMenu() {
        System.out.println("\n  ╔══════════════════════════════════════════════╗");
        System.out.println("  ║                   🏦 MENU 🏦                 ║");
        System.out.println("  ╠══════════════════════════════════════════════╣");
        System.out.println("  ║  1. Check Balance                            ║");
        System.out.println("  ║  2. Deposit Funds                            ║");
        System.out.println("  ║  3. Withdraw Funds                           ║");
        System.out.println("  ║  4. Exit                                     ║");
        System.out.println("  ╚══════════════════════════════════════════════╝");
    }

    private int getChoice() {
        System.out.print("  Select option (1-4): ");
        String input = scanner.nextLine().trim();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void checkBalance() {
        System.out.println("\n  ┌──────────────────────────────────────────────┐");
        System.out.println("  │               ACCOUNT BALANCE                │");
        System.out.println("  ├──────────────────────────────────────────────┤");
        System.out.printf ("  │  Account No : %-30s │%n", account.getAccountNumber());
        System.out.printf ("  │  Balance    : $%-29.2f │%n", account.getBalance());
        System.out.println("  └──────────────────────────────────────────────┘");
    }

    private void handleDeposit() {
        System.out.println("\n  ┌──────────────────────────────────────────────┐");
        System.out.println("  │                DEPOSIT FUNDS                 │");
        System.out.println("  └──────────────────────────────────────────────┘");
        System.out.print("  Enter deposit amount: $");

        double amount = getAmountInput();
        if (amount <= 0) {
            System.out.println("\n  ❌ Deposit failed! Amount must be greater than $0.");
            return;
        }

        if (account.deposit(amount)) {
            System.out.printf("\n  ✅ Successfully deposited $%.2f.%n", amount);
            System.out.printf("  New Balance: $%.2f%n", account.getBalance());
        } else {
            System.out.println("\n  ❌ Deposit failed. Invalid system error.");
        }
    }

    private void handleWithdrawal() {
        System.out.println("\n  ┌──────────────────────────────────────────────┐");
        System.out.println("  │               WITHDRAW FUNDS                 │");
        System.out.println("  └──────────────────────────────────────────────┘");
        System.out.print("  Enter withdrawal amount: $");

        double amount = getAmountInput();
        if (amount <= 0) {
            System.out.println("\n  ❌ Withdrawal failed! Amount must be greater than $0.");
            return;
        }

        if (amount > account.getBalance()) {
            System.out.println("\n  ❌ Withdrawal failed! Insufficient funds.");
            System.out.printf("  Current Available Balance: $%.2f%n", account.getBalance());
            return;
        }

        if (account.withdraw(amount)) {
            System.out.printf("\n  ✅ Successfully withdrew $%.2f.%n", amount);
            System.out.printf("  Remaining Balance: $%.2f%n", account.getBalance());
        } else {
            System.out.println("\n  ❌ Withdrawal failed. Please try again.");
        }
    }

    private double getAmountInput() {
        String input = scanner.nextLine().trim();
        try {
            return Double.parseDouble(input);
        } catch (NumberFormatException e) {
            return -1.0;
        }
    }
}

// ── Main Entry Class ─────────────────────────────────────────────────────────
public class ATMInterface {
    public static void main(String[] args) {
        // Initialize a user bank account: Acc No = "12345678", PIN = "4321", Initial Balance = $500.00
        BankAccount userAccount = new BankAccount("12345678", "4321", 500.00);

        // Instantiate ATM and hook it up to the bank account
        ATM atm = new ATM(userAccount);

        // Run the ATM interface
        atm.start();
    }
}
