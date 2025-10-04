class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}
class BankAccount{
    private double balance = 5000;

    public void withdraw(double amount) throws InsufficientBalanceException{
        if ( amount > balance){
            throw new InsufficientBalanceException("Insufficient Balance"+balance);
        }
        else {
            balance -=amount;
            System.out.println("withdraw " + amount + ", Balance remaining " +balance);
        }
    }
}


public class BankWithdraw {
    public static void main (String[] args){
        BankAccount Acc=new BankAccount();
        try {
            Acc.withdraw(1000);
        }catch (InsufficientBalanceException e ){
            System.out.println(e.getMessage());
        }finally  { // finally is a method in java
            System.out.println("process is excecuted");
        }

    }
}




