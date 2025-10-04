
class Person
{
    private  String name;
    private int adhar_no;
    private int account_no;
    private double balance;

Person(String n ,int a,int acc){
    name= n;
    adhar_no=a;
    account_no=acc;

}
public void deposit(double d){
    balance += d;
}
public  void withdraw(double k) {
    balance -= k;
}
public double getBalance(){
    return  balance;
}
public void getInfo(){
    System.out.println("Name: "+name);
    System.out.println("Adhar No: "+adhar_no);
    System.out.println("Account No: "+ account_no);
    System.out.println("Bank Balance: "+ balance);
}
}


public class bank {
    public static void main(String[] args){

        Person p1 = new Person("Mahesh Kale", 6396655,2003);
        p1.deposit(20000);
        p1.withdraw(10000);
        System.out.println("Balance: "+ p1.getBalance());
        p1.getInfo();

    }
}
