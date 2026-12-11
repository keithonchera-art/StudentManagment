public class Main {

    public static void main(String[] args) {

        // 1. Creating the first account using the parameterised constructor
        BankAccount account1 = new BankAccount(
            "ACC001",
            "John Kamau",
            "Savings",
            15000
        );

        // 2. Creating the second account using the default constructor
        BankAccount account2 = new BankAccount();

        // Using setters to modify the second account's information
        account2.setAccountNumber("ACC002");
        account2.setAccountHolder("Mary Wanjiku");
        account2.setAccountType("Current");

        // 3. Displaying the initial account details
        System.out.println("INITIAL ACCOUNT INFORMATION");

        account1.displayAccountDetails();
        account2.displayAccountDetails();

        // 4. Demonstrating getters
        System.out.println("\nACCESSING ACCOUNT INFORMATION");

        System.out.println("Account Holder: " + account1.getAccountHolder());
        System.out.println("Account Number: " + account1.getAccountNumber());
        System.out.println("Account Type: " + account1.getAccountType());
        System.out.println("Current Balance: KSh " + account1.getBalance());

        // 5. Demonstrating deposits
        System.out.println("\nDEPOSIT TRANSACTIONS");

        account1.deposit(5000);
        account2.deposit(10000);

        // 6. Demonstrating withdrawals
        System.out.println("\nWITHDRAWAL TRANSACTIONS");

        account1.withdraw(3000);
        account2.withdraw(2000);

        // 7. Handling invalid transactions
        System.out.println("\nTESTING INVALID TRANSACTIONS");

        account1.deposit(-500);
        account2.withdraw(-1000);

        // Attempting to withdraw more than the available balance
        account1.withdraw(50000);

        // 8. Displaying final account details
        System.out.println("\nFINAL ACCOUNT INFORMATION");

        account1.displayAccountDetails();
        account2.displayAccountDetails();

    }
}

 
