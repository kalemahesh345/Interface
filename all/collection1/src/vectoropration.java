import java.util.ArrayList;
import java.util.Vector;

public class vectoropration {
    public static void main(String[] args){
        ArrayList<Integer> l2=new ArrayList<>();
        l2.add(100);
        l2.add(20);
        Vector<Integer> list=new Vector<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        System.out.println(list);
//        list.add(1,4);
//        l2.addAll(list);
//        System.out.println("Element get: "+list.get(2));
//        System.out.println("ElementAt: "+ list.elementAt(5) );
//        System.out.println("first element: "+list.firstElement());
//        System.out.println("last element: "+list.lastElement());
//        list.set(2,10);
//        System.out.println("setelem: "+ list);
//        list.setElementAt(15,1);
//        System.out.println("setelementAT: "+list);
//        list.insertElementAt(20,5);
//        System.out.println("insert Element: "+list);
//        System.out.println("remove: "+ list.remove(1));
//        System.out.println("remove: "+ list.remove(5));
//        System.out.println("removeAll: "+list.removeAll(l2));
//        list.removeAllElements();
//        System.out.println("removeAllelement: " +  list);
//        list.removeElement(1);
//        System.out.println("remove element: " +list);
//        list.removeElementAt(1);
//        System.out.println("remove elementAt: "+ list);
//        System.out.println("size: "+ list.size());
//        System.out.println("capacity: "+list.capacity());
        list.ensureCapacity(20);
        System.out.println("ensure capacity: "+list  );
        System.out.println("capacity: "+list.capacity());
    }
}

