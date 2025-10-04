class Bank {
    int balance = 1000;

    synchronized void deposit(int amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + " | Balance: " + balance);
    }

    synchronized void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " | Balance: " + balance);
        } else {
            System.out.println("Not enough balance to withdraw: " + amount);
        }
    }

    synchronized void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }
}

class MyTransaction extends Thread {
    Bank bank;
    String type;
    int amount;

    MyTransaction(Bank bank, String type, int amount) {
        this.bank = bank;
        this.type = type;
        this.amount = amount;
    }

    public void run() {
        if (type.equals("deposit")) bank.deposit(amount);
        else if (type.equals("withdraw")) bank.withdraw(amount);
        else if (type.equals("check")) bank.checkBalance();
    }
}

public class BankingSys {
    public static void main(String[] args) {
        Bank bank = new Bank();

        new MyTransaction(bank, "deposit", 500).start();
        new MyTransaction(bank, "withdraw", 300).start();
        new MyTransaction(bank, "check", 0).start();
    }
}
