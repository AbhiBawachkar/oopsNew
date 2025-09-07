package Encapsulation;

public class Bank {
    private int accountNumber;
    private int balance;

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public int getBalance() {
        return balance;
    }

    public void deposit(int money) {
        if (money < 0) {
            System.out.println("You cannot deposit negative amount");
        } else {
            balance = balance + money;
        }
    }
    public void withdraw(int money) {
        if (money < 0) {
            System.out.println("You cannot withdraw negative amount");
        }
        else {
            balance = balance - money;
        }
    }

    public static void main(String[] args) {
        Bank sbi = new Bank();
        sbi.setAccountNumber(69420);
        System.out.println(sbi.accountNumber);
        sbi.deposit(1000);
        System.out.println(sbi.balance);
        sbi.balance = 1500;
        System.out.println(sbi.balance);
    }
}