
package banking;

public class Main {

    public static void main(String[] args) {

        // Creating the first bank account
        BankAccount account1 = new BankAccount("001", "Griffin", 50000);

        // Creating the second bank account
        BankAccount account2 = new BankAccount("002", "John", 30000);

        // Displaying account details
        System.out.println("===== ACCOUNT 1 =====");
        account1.displayAccountDetails();

        System.out.println("\n===== ACCOUNT 2 =====");
        account2.displayAccountDetails();

        // Testing deposit
        System.out.println("\n===== DEPOSIT TEST =====");
        account1.deposit(5000);

        // Testing withdrawal
        System.out.println("\n===== WITHDRAWAL TEST =====");
        account2.withdraw(2000);

        // Testing getters
        System.out.println("\n===== GETTER TEST =====");
        System.out.println("Account Holder: " + account1.getAccountHolder());
        System.out.println("Account Balance: " + account1.getBalance());

        // Testing setters
        System.out.println("\n===== SETTER TEST =====");
        account1.setAccountHolder("Griffin Origa");
        account1.setBalance(60000);

        // Display updated account details
        account1.displayAccountDetails();

        // Testing validation
        System.out.println("\n===== VALIDATION TEST =====");
        account1.setBalance(-500);
        account2.withdraw(50000);
    }
}
