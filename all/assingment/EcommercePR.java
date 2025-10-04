
class ProductImg extends Thread{
    public void run(){
        System.out.println("Fetching product Image....");
    }
}

class ProductPrice extends Thread{
    public void run(){
        System.out.println("Fetching product price...");
    }
}
class Productreviews extends Thread{
    public void run(){
        System.out.println("Fetching product reviews....");
    }
}




public class EcommercePR {
    public static void main(String[] args){

        ProductImg Pimg=new ProductImg();
        ProductPrice pp=new ProductPrice();
        Productreviews pr=new Productreviews();
        Pimg.start();
        pp.start();
        pr.start();


    }
}
