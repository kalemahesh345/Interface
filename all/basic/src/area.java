import java.util.Scanner;
public class area {
    public static void main{
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a radius: ");
        final float pi = 3.14f;
        final radius = sc.nextFloat();
        float area = pi*radius*radius;
        System.out.println("the area of the circle is: " +area);
    }
}

