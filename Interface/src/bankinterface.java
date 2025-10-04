
interface  BankAccount{
    void deposit(double d);
    void withdraw(double w);
}
class Account implements BankAccount
{
    private String Account_No;
    private double balance;

    Account(String a,double b)
    {
        Account_No = a;
        balance = b;

    }
    @Override
    public void deposit(double d)
    {
        balance += d;
    }
    @Override
    public void withdraw(double w)
    {
        if((balance - w) < 0)
        {
            System.out.println("Insufficient Balance");
        }
        else {
         balance -= w;
        }
    }
    public double getBalance(){
        return balance;
    }
    public String getAccount_No()
    {
        return Account_No;
    }

    public void display()
    {

        System.out.println("Account No: " + Account_No);
        System.out.println("Balance: " + balance);

    }
}


public class bankinterface {
    public static void main(String[] args){

        Account b = new Account("17555",1000);
        b.display();
//        b.deposit(1000);
        b.withdraw(1500);
        b.display();

    }
}


