import java.util.*;

public class Frequent_Number {
    public static int MostFrequent(ArrayList<Integer> nums , int key){
        int result[] = new int[1000];

        for(int i=0 ; i<nums.size()-1 ; i++){
            if(nums.get(i)==key){
                result[nums.get(i+1)]++;
            }
        }

        int max = Integer.MIN_VALUE;
        int maxCount = 0;
        for(int i=0 ; i<1000 ; i++){
            if(result[i]>maxCount){
                maxCount = result[i];
                max = i;
            }
        }
        return max;
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(1);
        nums.add(100);
        nums.add(1);
        nums.add(200);
        nums.add(1);
        nums.add(100);

        int key = 1;
        System.out.println(MostFrequent(nums, key));
        s.close();
    }
}