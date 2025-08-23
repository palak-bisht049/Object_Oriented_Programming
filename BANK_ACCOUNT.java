class BankAccount {
    // Static variables
    static String bankName = "MyBank";
    static int totalAccounts = 0;
    
    // Final variable
    final String accountNumber;
    String accountHolderName;
    double balance;
    
    // Constructor using 'this' to resolve ambiguity
    public BankAccount(String accountNumber, String accountHolderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
        totalAccounts++;
    }
    
    // Static method
    static void getTotalAccounts() {
        System.out.println("Total accounts: " + totalAccounts);
    }
    
    // Display details with instanceof check
    void displayDetails() {
        if (this instanceof BankAccount) {
            System.out.println("Bank: " + bankName);
            System.out.println("Account Holder: " + accountHolderName);
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Balance: $" + balance);
            System.out.println("------------------------");
        }
    }
    
    // Deposit method
    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: $" + amount);
    }
    
    // Withdraw method
    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: $" + amount);
        } else {
            System.out.println("Insufficient funds!");
        }
    }
}

public class BANK_ACCOUNT {
    public static void main(String[] args) {
        System.out.println("Welcome to " + BankAccount.bankName);
        
        // Create bank accounts
        BankAccount account1 = new BankAccount("123456", "John Doe", 1000.0);
        BankAccount account2 = new BankAccount("789012", "Jane Smith", 2000.0);
        
        // Show total accounts
        BankAccount.getTotalAccounts();
        System.out.println();
        
        // Display account details
        account1.displayDetails();
        account2.displayDetails();
        
        // Perform transactions
        System.out.println("Performing transactions:");
        account1.deposit(500.0);
        account1.withdraw(200.0);
        account2.withdraw(2500.0); // This should show insufficient funds
        
        System.out.println();
        System.out.println("Updated account details:");
        account1.displayDetails();
        account2.displayDetails();
        
        // Demonstrate final variable cannot be changed
        System.out.println("Account 1 number (final): " + account1.accountNumber);
        // account1.accountNumber = "999999"; // This would cause compilation error
    }
}









//OUTPUT ->

// Welcome to MyBank
// Total accounts: 2

// Bank: MyBank
// Account Holder: John Doe
// Account Number: 123456
// Balance: $1000.0
// ------------------------
// Bank: MyBank
// Account Holder: Jane Smith
// Account Number: 789012
// Balance: $2000.0
// ------------------------
// Performing transactions:
// Deposited: $500.0
// Withdrew: $200.0
// Insufficient funds!

// Updated account details:
// Bank: MyBank
// Account Holder: John Doe
// Account Number: 123456
// Balance: $1300.0
// ------------------------
// Bank: MyBank
// Account Holder: Jane Smith
// Account Number: 789012
// Balance: $2000.0
// ------------------------
// Account 1 number (final): 123456