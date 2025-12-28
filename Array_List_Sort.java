import java.util.ArrayList;
import java.util.Collections;

public class Array_List_Sort {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(4);
        list.add(5);
        list.add(2);
        list.add(3);

        System.out.println(list);
        Collections.sort(list); //asecnding
        System.out.println(list);

        //descending 
        Collections.sort(list,Collections.reverseOrder());
        // Collections.reverseOrder() this is Coparator
        System.out.println(list);
    }
}
