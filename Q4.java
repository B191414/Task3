package TASK3;

class BankAccount {
    static double interestRate = 5.0; 
    double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    static void changeInterestRate(double newRate) {
        interestRate = newRate;
    }
}

public class Q4 {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(5000);
        BankAccount a2 = new BankAccount(8000);

        BankAccount.changeInterestRate(7.5);

        System.out.println("A1 interest: " + BankAccount.interestRate);
        System.out.println("A2 interest: " + BankAccount.interestRate);
    }
}
