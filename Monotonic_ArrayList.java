import java.util.ArrayList;

public class Monotonic_ArrayList {
    public static boolean isMonotonic(ArrayList<Integer> list){
        int mono = 0;
        if(list.get(0)>list.get(1)){
            mono = 1;
        }
        if(mono == 1){
            for(int i=0 ; i<list.size()-1 ; i++){
                if(list.get(i)<list.get(i+1)){
                    return false;
                }
            }
            return true;
        }else{
            for(int i=0 ; i<list.size()-1 ; i++){
                if(list.get(i)>list.get(i+1)){
                    return false;
                }
            }
            return true;
        } 


    //Another Approch
        // boolean inc = true;
        // boolean dcr = true;
        // for(int i=0 ; i<list.size()-1 ; i++){
        //     if(list.get(i)>list.get(i+1)){
        //         inc = false;
        //     }
        //     if(list.get(i)<list.get(i+1)){
        //         dcr = false;
        //     }
        // }
        // return inc || dcr;
    }
    public static void main(String arg[]){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(2);
        list.add(3);
        System.out.println(isMonotonic(list));
    }
}
