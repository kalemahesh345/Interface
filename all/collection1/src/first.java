import java.util.ArrayList;
import java.util.List;

public class first {
    public static void main(String[] args){
        List<String> arr=new ArrayList<>();
        arr.add("Apple");
        arr.add("banana");
        arr.add("cherry");
        arr.remove(1);
        System.out.println("element: "+ arr.get(1));

    }
}
