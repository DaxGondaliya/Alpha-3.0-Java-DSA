import java.util.ArrayList;

public class Multi_Dimentsion_Array_List {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> Mainlist = new ArrayList<>();
        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        ArrayList<Integer> list3 = new ArrayList<>();

        for(int i=1 ; i<=5 ; i++){
            list1.add(i);
            list2.add(i*2);
            list3.add(i*3);
        }

        Mainlist.add(list1);
        Mainlist.add(list2);
        Mainlist.add(list3);

        System.out.println(Mainlist);

        // or
        for(int i=0 ; i<Mainlist.size() ; i++){
            ArrayList<Integer> CurrList = new ArrayList<>();
            CurrList = Mainlist.get(i);
            for(int j=0 ; j<CurrList.size() ; j++){
                System.out.print(CurrList.get(j) + " ");
            }
            System.out.println();
        }
    }
}
