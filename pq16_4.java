import java.util.*;

public class pq16_4{
    public static int TrappedRainWater(int height[]){
        int n = height.length;

        //left max boundary array
        int leftMax[] = new int[n];
        leftMax[0] = height[0];
        for(int i=1 ; i<n ;i++){
            leftMax[i] = Math.max(height[i] , leftMax[i-1]);
        }

        //right max bondary array
        int rightMax[] = new int[n];
        rightMax[n-1] = height[n-1];
        for(int i=n-2 ; i>=0 ; i--){
            rightMax[i] = Math.max(height[i] , rightMax[i+1]);
        }

        //trapped water
        int MaxTrappedWater = 0;
        for(int i=0 ; i<n ; i++){
            int waterlevel = Math.min(leftMax[i] , rightMax[i]);
            MaxTrappedWater += waterlevel - height[i];
        }
        return MaxTrappedWater;
    }


    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter sixe of Array : ");
        int n = s.nextInt();
        int height[] = new int[n];
        for(int i=0 ; i<n ; i++){
            height[i] = s.nextInt();
        }
        System.out.print("Maximum Trapper Rain Water = " + TrappedRainWater(height));
    }
}