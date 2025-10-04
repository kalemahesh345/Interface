import java.util.ArrayList;
import java.util.Vector;

public class Threadarryalist {
    public static void main(String[] args) {
        Vector<Integer> list = new Vector<>();
        Thread t1 = new Thread(() -> {
             for (int i=1;i<6000;i++){
               list.add(1);

}
        });
        Thread t2=new Thread(()->{
             for(int i=1;i<6000;i++){
                 list.add(2);
             }
        });
        t1.start();
        t2.start();
        try{
            t1.join();
            t2.join();
        }catch (Exception e){
            System.out.println("Error is here");
        }
        System.out.println(list.size());
    }
}
