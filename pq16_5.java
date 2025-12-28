import java.util.*;

public class pq16_5{
    public static void Solution(int nums[]){
        for(int i=0 ; i<nums.length ; i++){
            for(int j=i+1 ; j<nums.length ; j++){
                for(int k=j+1 ; k<nums.length ; k++){
                    if(nums[i] + nums[j] + nums[k] == 0){
                        System.out.print("{" + nums[i] + "," + nums[j] + "," + nums[k] + "} ");
                    }
                }
            }
        }
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter sixe of array : ");
        int n = s.nextInt();
        int nums[] = new int[n];
        for(int i=0 ; i<n ;i++){
            nums[i] = s.nextInt();
        }
        Solution(nums);
    }
}