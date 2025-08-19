// Base Class
class BankAccount {
    public int accountNumber;        // Public → accessible everywhere
    protected String accountHolder;  // Protected → accessible in same package & subclass
    private double balance;          // Private → only inside this class

    // Constructor
    public BankAccount(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Public Getter for balance
    public double getBalance() {
        return balance;
    }

    // Public Setter for balance (deposit/withdraw)
    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Deposit method
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    // Display Account details
    public void displayAccount() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

// Subclass
class SavingsAccount extends BankAccount {
    private double interestRate;

    // Constructor
    public SavingsAccount(int accountNumber, String accountHolder, double balance, double interestRate) {
        super(accountNumber, accountHolder, balance);
        this.interestRate = interestRate;
    }

    // Demonstrating access modifiers
    public void displaySavingsAccount() {
        // accountNumber is public → accessible
        System.out.println("Account Number: " + accountNumber);

        // accountHolder is protected → accessible in subclass
        System.out.println("Account Holder: " + accountHolder);

        // balance is private → cannot access directly, must use getter
        System.out.println("Balance: " + getBalance());

        System.out.println("Interest Rate: " + interestRate + "%");
    }
}

// Main Class
public class BankAccountManagement {
    public static void main(String[] args) {
        // Create normal BankAccount
        BankAccount acc1 = new BankAccount(101, "Alice", 5000);
        acc1.displayAccount();

        // Deposit & Withdraw
        acc1.deposit(2000);
        acc1.withdraw(3000);
        System.out.println("Updated Balance: " + acc1.getBalance());

        System.out.println("----------------------");

        // Create SavingsAccount
        SavingsAccount sa = new SavingsAccount(202, "Bob", 10000, 5.5);
        sa.displaySavingsAccount();
    }
}










//OUTPUT ->

// Account Number: 101
// Account Holder: Alice
// Balance: 5000.0
// Deposited: 2000.0
// Withdrawn: 3000.0
// Updated Balance: 4000.0
// ----------------------
// Account Number: 202
// Account Holder: Bob
// Balance: 10000.0
// Interest Rate: 5.5%
