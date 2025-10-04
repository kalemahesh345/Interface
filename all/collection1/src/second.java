
import java.util.LinkedList;
import java.util.List;

public class second {
    public static void main(String[] args){
        List<String> arr=new LinkedList<>();
        arr.add("Apple");
        arr.add("banana");
        arr.add("cherry");
        arr.remove(1);
        System.out.println("element: "+ arr.get(1));

    }
}
