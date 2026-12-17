class BankAccount {
    long accountNumber;
    String holderName;
    double balance;

    BankAccount(long acc, String name, double balance) {
        this.accountNumber = acc;
        this.holderName = name;
        this.balance = balance;
    }

    BankAccount(BankAccount b) {
        this.accountNumber = b.accountNumber;
        this.holderName = b.holderName;
        this.balance = b.balance;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;

    SavingsAccount(BankAccount b, double rate, double min) {
        super(b);
        interestRate = rate;
        minimumBalance = min;
    }

    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Withdrawal Rejected");
        }
    }

    void creditInterest() {
        balance += balance * interestRate / 100;
    }
}

public class Main {
    public static void main(String[] args) {

        BankAccount b = new BankAccount(12345, "Arun", 10000);

        SavingsAccount s = new SavingsAccount(b, 5, 2000);

        s.display();

        s.withdraw(3000);
        s.withdraw(6000);

        s.creditInterest();

        System.out.println("\nFinal Account Details:");
        s.display();
    }
}