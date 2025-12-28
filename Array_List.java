import java.util.ArrayList;

public class Array_List {
    public static void main(String arg[]) {
        ArrayList<Integer> list = new ArrayList<>();

        //Add operation O(1)
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        list.add(4, 11); //O(n)

        System.out.println(list);

        //Get operation O(1)
        int element = list.get(2);

        System.out.println(element);

        //Delete O(n) 
        list.remove(3);

        System.out.println(list);

        //Set O(n)
        list.set(2, 10);

        System.out.println(list);

        //Contains O(n)
        System.out.println(list.contains(1));
        System.out.println(list.contains(11));
    }
}
