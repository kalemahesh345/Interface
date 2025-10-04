
class Account {
    private int balance = 5000;

    public synchronized void withdraw(String name, int amount) {
        if (balance >= amount) {
            System.out.println(name + "is withdraw" + amount);
            balance -= amount;
        } else {
            System.out.println(name + " failed to withdraw insufficient balance");
        }
    }
}

class TransactionThread extends Thread {
    Account acc;
    String name;
    int amount;

    TransactionThread(Account acc, String name, int amount) {
        this.acc = acc;
        this.name = name;
        this.amount = amount;
    }

    public void run() {
        acc.withdraw(name, amount);
    }
}

public class BankT {
    public static void main(String[] args) {
        Account acc = new Account();
        new TransactionThread(acc, "Dnyanu", 4500).start();
        new TransactionThread(acc, "vivek", 600).start();
    }
}