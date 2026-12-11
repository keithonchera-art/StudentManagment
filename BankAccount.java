
public class BankAccount {

    // 1. Private attributes (Encapsulation)
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    // 2. Default constructor
    public BankAccount() {
        this.accountNumber = "TEMP-001";
        this.accountHolder = "Default Account";
        this.accountType = "Savings";
        this.balance = 0.0;
    }

    // 3. Parameterised constructor
    public BankAccount(String accountNumber, String accountHolder,
                       String accountType, double balance) {

        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }

        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder cannot be empty.");
        }

        if (!accountType.equalsIgnoreCase("Savings")
                && !accountType.equalsIgnoreCase("Current")) {
            throw new IllegalArgumentException(
                "Account type must be Savings or Current.");
        }

        if (balance < 0) {
            throw new IllegalArgumentException(
                "Initial balance cannot be negative.");
        }

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.accountType = accountType;
        this.balance = balance;
    }

    // 4. Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    // 5. Setters
    public void setAccountNumber(String accountNumber) {
        if (accountNumber != null && !accountNumber.trim().isEmpty()) {
            this.accountNumber = accountNumber;
        } else {
            System.out.println("Invalid account number.");
        }
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder != null && !accountHolder.trim().isEmpty()) {
            this.accountHolder = accountHolder;
        } else {
            System.out.println("Account holder cannot be empty.");
        }
    }

    public void setAccountType(String accountType) {
        if (accountType != null &&
            (accountType.equalsIgnoreCase("Savings")
            || accountType.equalsIgnoreCase("Current"))) {

            this.accountType = accountType;
        } else {
            System.out.println("Invalid account type.");
        }
    }

    // 6. Deposit method
    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful.");
            System.out.println("Amount deposited: KSh " + amount);
        } else {
            System.out.println("Invalid deposit. Amount must be positive.");
        }
    }

    // 7. Withdraw method
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance. Withdrawal declined.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful.");
            System.out.println("Amount withdrawn: KSh " + amount);
        }
    }

    // 8. Display account details
    public void displayAccountDetails() {

        System.out.println("\n========== BANK ACCOUNT DETAILS ==========");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + accountType);
        System.out.println("Available Balance: KSh " + balance);
        System.out.println("==========================================");
    }
}

