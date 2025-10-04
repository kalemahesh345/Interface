abstract class BankAccount
{
    private  String Account_No;
    private  double balance;


    BankAccount(String Account_No, double balance)
    {
        System.out.println("I am constructor");
        this.Account_No = Account_No;
        this.balance = balance;
    }
    abstract void deposit(double d);
    abstract void withdraw(double w) ;


     public void setBalance(double b)
     {
         balance = b;
     }
     public double getBalance()
     {
         return balance;
     }
     public  String getAccount_No()
     {
         return Account_No;
     }
}
class Saving extends BankAccount{

    Saving(String Account_No,double balance){
        super(Account_No,balance);
    }
    @Override
    void deposit(double d)
    {
        setBalance(getBalance() );
    }
    @Override
    void withdraw(double w)
    {
        setBalance(getBalance() -w);
    }
    void display()
    {
        System.out.println("Saving Account Information: ");
        System.out.println("Account No: " +getAccount_No());
        System.out.println("Balance: " +getBalance());

    }
}

class Current extends BankAccount{

    Current(String Account_No,double balance){
        super(Account_No,balance);
    }
    @Override
    void deposit(double d)
    {
        setBalance(getBalance() );
    }
    @Override
    void withdraw(double w)
    {
        setBalance(getBalance() -w);
    }
    void display()
    {
        System.out.println("Credit Account Information: ");
        System.out.println("Account No: " +getAccount_No());
        System.out.println("Balance: " +getBalance());

    }
}


public class Bank {
    public static void main(String[] args){
        Saving s=new Saving("652444647",20000);
        Current c=new Current("5656465",500);

        s.display();
        s.deposit(1000);
        s.display();
        s.withdraw(500);
        s.display();
        c.display();
        c.withdraw(500);
        c.display();
    }
}
