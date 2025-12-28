import java.util.*;

public class pq16_1{
    public static boolean FindDuplicate(int nums[]){
        for(int i=0 ; i<nums.length ; i++){
            for(int j=i+1 ; j<nums.length ; j++){
                if(nums[i] == nums[j]){
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int n;
        System.out.print("Enter Size of Array : ");
        n = s.nextInt();
        int nums[] = new int[n];
        for(int i=0 ; i<n ; i++){
            nums[i] = s.nextInt();
        }
        System.out.print(FindDuplicate(nums));
    }
}