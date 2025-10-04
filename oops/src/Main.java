
class Car
{
    String name;
    String color;
    int model;
    int number;


    Car(String n,String c ,int m,int n1){
        name = n;
        color = c;
        model = m;
        number = n1;

    }
    void display()
    {
        System.out.println("Name " + name);
        System.out.println("Color " + color);
        System.out.println("Model " + model);
        System.out.println("Number " + number);

    }
    void drive()
    {
        System.out.println("Car is driving");
    }
    void horn(){
        System.out.println("horn ok");
    }
    void breakk()
    {
        System.out.println("breakk pressed");
    }
    void accelarator()
    {
        System.out.println("Accelarator pressed");
    }

}

public class Main {
    public static void main(String[] args){

        Car s1= new Car("shift","red",2025,1111);
        s1.display();
        s1.drive();
        s1.horn();
        s1.accelarator();
        s1.breakk();
    }

}
