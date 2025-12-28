public class TrappedRainWater{
    public static int Trapped(int height[]){ // time complexitiy O(n)
        int n = height.length;

        //Find left max boundary array
        int leftMax[] = new int[n];
        leftMax[0] = height[0];
        for(int i=1 ; i<n ; i++){
            leftMax[i] = Math.max(height[i] , leftMax[i-1]);
        }
        
        //Find rigth max boundary array
        int rigthMax[] = new int[n];
        rigthMax[n-1] = height[n-1];
        for(int i=n-2 ; i>=0 ; i--){
            rigthMax[i] = Math.max(height[i] , rigthMax[i+1]);
        }

        int Trappedwater = 0;
        for(int i=0 ; i<n ; i++){
            
            int waterlevel = Math.min(leftMax[i] , rigthMax[i]);
            Trappedwater += waterlevel - height[i]; 
        }
        return Trappedwater;
    }

    public static void main(String arg[]){
        int height[] = {0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.print("Total Trapped water = " + Trapped(height));
    }
}