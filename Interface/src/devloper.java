import java.util.Scanner;

interface client
{
void input();
void output();

}
class Devloper implements  client{
    String s;
    public void input()
    {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the input: " );
        s=sc.nextLine();

    }
    public void output()
    {
        System.out.println(s);
    }
}


public class devloper {
    public static void main(String[] args){
        Devloper d = new Devloper();
        d.input();
        d.output();
    }
}
