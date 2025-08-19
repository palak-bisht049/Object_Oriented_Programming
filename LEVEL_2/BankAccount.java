class BankAccount {
    String accountHolder;
    String accountNumber;
    double balance;

    public BankAccount(String accountHolder, String accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.printf("Deposited $%.2f successfully.\n", amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0) {
            if (balance >= amount) {
                balance -= amount;
                System.out.printf("Withdrew $%.2f successfully.\n", amount);
            } else {
                System.out.println("Insufficient balance.");
            }
        } else {
            System.out.println("Invalid withdrawal amount.");
        }
    }

    public void displayBalance() {
        System.out.printf("Current Balance: $%.2f\n", balance);
    }

    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("John Smith", "123456789", 1000.00);
        account1.displayBalance();
        account1.deposit(500);
        account1.withdraw(200);
        account1.withdraw(2000);
        account1.displayBalance();
    }
}






//OUTPUT->
// Current Balance: $1000.00
// Deposited $500.00 successfully.
// Withdrew $200.00 successfully.
// Insufficient balance.
// Current Balance: $1300.00