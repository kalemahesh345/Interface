import java.util.ArrayList;

class Item{

    String name;

    double price;

    int quantity;

    boolean isExpired;


    Item(String name,double price,int quantity,boolean isExpired){
         this.name=name;
         this.price=price;
         this.quantity=quantity;
         this.isExpired=isExpired;

    }
    public void display(){
        System.out.println(name);
        System.out.println(quantity);
    }
}



public class removeif {
    public static void main(String[] args){
        ArrayList<Item> cart=new ArrayList<>();
        Item item1= new Item("Milk",25,2,false);
        Item item2= new Item("Bread",20,1,true);
        Item item3= new Item("Eggs",12,5,false);
        Item item4= new Item("Juice",60,1,true);
        Item item5= new Item("Rice",40,3,false);

        cart.add(item1);
        cart.add(item2);
        cart.add(item3);
        cart.add(item4);
        cart.add(item5);

        cart.removeIf(item -> item.isExpired);

        double grandtotal = 0;

        for (Item a:cart){

            a.display();
            double totalprice = a.price + a.quantity;
            System.out.println("name: "+ a.name +"quantity: "+ a.quantity + "totalprice: "+totalprice);
            grandtotal=totalprice;

        }
        System.out.println("grandtotal: "+ grandtotal);
    }
}
