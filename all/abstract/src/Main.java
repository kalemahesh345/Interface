

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
abstract class Animal{

    abstract void sound();

}

class Dog extends Animal
{
    @Override
    void sound()
    {
        System.out.println("Dog barks");
    }
}

class Lion extends Animal{
    @Override
    void sound()
    {
        System.out.println("Lion roar");
    }

}

public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
//        Animal a = new Animal();
        Dog d = new Dog();
        Lion l = new Lion();
        d.sound();
        l.sound();
    }
}