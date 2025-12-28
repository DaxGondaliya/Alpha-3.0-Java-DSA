import java.util.ArrayList;

public class Container_With_Most_Water {
    //Two Pointer Approch
    public static int MostWater(ArrayList<Integer> height){
        int Maxwater = 0;
        int left = 0;
        int right = height.size()-1;

        while(left<right){
            int h = Math.min(height.get(right), height.get(left));
            int w = right-left;
            int water = h*w;
            Maxwater = Math.max(Maxwater, water);
            if(height.get(left)>height.get(right)){
                right--;
            }else{
                left++;
            }
        }
        return Maxwater;
    }
    public static void main(String[] args) {
        ArrayList<Integer> height = new ArrayList<>();
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);

        System.out.println(MostWater(height));
    }
}