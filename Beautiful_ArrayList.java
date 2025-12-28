import java.util.*;

public class Beautiful_ArrayList {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        int n = s.nextInt();
        for(int i=0 ; i<n ; i++){
            list.add(i+1);
        }
        for(int i=0 ; i<list.size() ; i++){
            int temp = list.get(i+1);
            list.add(i+1,list.get(i+2));
            list.add(i+2,temp);
            i++;
        }
        System.out.println(list);
        s.close();
    }
}
