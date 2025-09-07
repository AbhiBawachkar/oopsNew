package Encapsulation;

public class BankAIEx {
    private int accountNumber;
    private double balance;

    // Constructor to initialize account number and balance
    //Example of Parameterized Constructor
    public BankAIEx(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Getter for accountNumber
    public int getAccountNumber() {
        return accountNumber;
    }

    // Setter for accountNumber
    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    // Setter for balance - usually balance is updated via deposit/withdraw methods,
    // but setter is provided for completeness with validation
    public void setBalance(double balance) {
        if (balance < 0) {
            System.out.println("Balance cannot be negative");
        } else {
            this.balance = balance;
        }
    }

    // Method to deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount + ". New balance: " + balance);
        } else {
            System.out.println("Deposit amount must be positive");
        }
    }

    // Method to withdraw money
    public void withdraw(double amount) {
        if (amount > 0) {
            if (amount <= balance) {
                balance -= amount;
                System.out.println("Withdrawn: " + amount + ". New balance: " + balance);
            } else {
                System.out.println("Insufficient funds. Withdrawal failed.");
            }
        } else {
            System.out.println("Withdrawal amount must be positive");
        }
    }

    public static void main(String[] args) {
        BankAIEx sbi = new BankAIEx(69420,100000);
        sbi.setAccountNumber(123456);
        sbi.deposit(15000);
        sbi.deposit(-1);
        sbi.withdraw(115000);


    }
}

