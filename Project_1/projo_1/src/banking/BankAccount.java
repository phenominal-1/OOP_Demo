package banking;

public class BankAccount {
    // Private encapsulated attributes
    private String accountNumber;
    private String accountHolder;
    private String accountType; // "Savings" or "Current"
    private double balance;


    public BankAccount() {
        this("ACC-0000", "Unknown Holder", "Savings", 0.0);
    }

    public BankAccount(String accountNumber, String accountHolder, String accountType, double initialBalance) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }

        this.accountNumber = accountNumber;
        setAccountHolder(accountHolder); 
        setAccountType(accountType);     
        this.balance = initialBalance;
    }

    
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

    
    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.isBlank()) {
            throw new IllegalArgumentException("Account holder name cannot be empty.");
        }
        this.accountHolder = accountHolder;
    }

    public void setAccountType(String accountType) {
        if (accountType == null || 
           (!accountType.equalsIgnoreCase("Savings") && !accountType.equalsIgnoreCase("Current"))) {
            throw new IllegalArgumentException("Account type must be either 'Savings' or 'Current'.");
        }
        this.accountType = accountType;
    }


    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance += amount;
        System.out.printf("Deposited KES %.2f into %s. New balance: KES %.2f%n", amount, accountNumber, balance);
    }

    
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds. Available balance: KES " + balance);
        }
        balance -= amount;
        System.out.printf("Withdrew KES %.2f from %s. New balance: KES %.2f%n", amount, accountNumber, balance);
    }

    
    public void displayAccountDetails() {
        
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + accountType);
        System.out.printf("Current Balance: KES %.2f%n", balance);
    
    }
}