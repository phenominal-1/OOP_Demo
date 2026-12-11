package banking;

public class Main {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("ACC-1001", "Amina Kamau", "Savings", 15000.00);
        BankAccount account2 = new BankAccount(); // Uses default constructor

        account2.setAccountHolder("Henry Olunga");
        account2.setAccountType("Current");

        System.out.println("Primary Account Holder: " + account1.getAccountHolder());
        account1.displayAccountDetails();
        account2.displayAccountDetails();

        System.out.println("\n--- Valid Transactions ---");
        account1.deposit(5000.00);
        account1.withdraw(3500.00);
        account2.deposit(10000.00);

        System.out.println("\n--- Testing Invalid Transactions ---");

        
        try {
            account1.deposit(-500.00);
        } catch (IllegalArgumentException e) {
            System.out.println("Blocked invalid deposit: " + e.getMessage());
        }

        try {
            account2.withdraw(25000.00);
        } catch (IllegalArgumentException e) {
            System.out.println("Blocked overdraft: " + e.getMessage());
        }

        
        try {
            BankAccount invalidAccount = new BankAccount("ACC-9999", "Test User", "Savings", -100.00);
        } catch (IllegalArgumentException e) {
            System.out.println("Blocked invalid account creation: " + e.getMessage());
        }

    
        System.out.println("\n--- Final Account Summary ---");
        account1.displayAccountDetails();
        account2.displayAccountDetails();
    }
}