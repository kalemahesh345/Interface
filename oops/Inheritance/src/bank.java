class BankAccount {
    protected String accountNumber;
    protected double balance;
    protected double interestRate;

    public BankAccount(String accountNumber, double balance, double interestRate) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.interestRate = interestRate;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited ₹" + amount + ". New balance: ₹" + balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }
}

class SavingsAccount extends BankAccount {
    private double minimumBalance;

    public SavingsAccount(String accountNumber, double balance, double interestRate, double minimumBalance) {
        super(accountNumber, balance, interestRate);
        this.minimumBalance = minimumBalance;
    }

    public void withdraw(double amount) {
        balance -= amount;
        System.out.println("Withdrawn ₹" + amount + ". New balance: ₹" + balance);
    }
}

public class bank {
    public static void main(String[] args) {
        BankAccount bankAcc = new BankAccount("BA123", 10000, 4.5);
        bankAcc.deposit(2000);

        SavingsAccount savingAcc = new SavingsAccount("SA456", 15000, 5.0, 5000);
        savingAcc.deposit(3000);
        savingAcc.withdraw(7000);
    }
}
