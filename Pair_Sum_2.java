import java.util.ArrayList;

public class Pair_Sum_2 {
    public static boolean isPairsumTwo(ArrayList<Integer> list , int target){
        int bp = -1;
        for(int i=0 ; i<list.size()-1 ; i++){
            if(list.get(i)>list.get(i+1)){
                bp = i;
            }
        }
        int left = bp+1;
        int right = bp;
        int n = list.size();
        while(left!=right){
            int sum = list.get(right) + list.get(left);
            if(sum == target){
                return true;
            }else if(sum<target){
                left = (left+1)%n;
            }else{
                right = (right-1+n)%n;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(11); 
        list.add(15);
        list.add(6);
        list.add(8);
        list.add(9);
        list.add(10);
        int target = 16;
        System.out.println(isPairsumTwo(list, target));
    }
}
