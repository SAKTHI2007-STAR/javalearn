public class BankInterestSystem {

    static class BankAccount {
        static double interestRate = 6.0;

        int accountNumber;
        double balance;

        BankAccount(int accountNumber, double balance) {
            this.accountNumber = accountNumber;
            this.balance = balance;
        }

        void display() {
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Balance: Rs. " + balance);
            System.out.println("Interest Rate: " + interestRate + "%");
            System.out.println("Interest: Rs. " +
                    calculateInterest(balance));
            System.out.println();
        }

        static void changeInterestRate(double rate) {
            interestRate = rate;
        }

        static double calculateInterest(double balance) {
            return balance * interestRate / 100;
        }
    }

    public static void main(String[] args) {

        BankAccount a1 = new BankAccount(1001, 50000);
        BankAccount a2 = new BankAccount(1002, 75000);
        BankAccount a3 = new BankAccount(1003, 100000);

        System.out.println("Before Interest Rate Change:");

        a1.display();
        a2.display();
        a3.display();

        BankAccount.changeInterestRate(8.0);

        System.out.println("After Interest Rate Change:");

        a1.display();
        a2.display();
        a3.display();

        System.out.println("Interest for Rs. 20000: Rs. " +
                BankAccount.calculateInterest(20000));
    }
}