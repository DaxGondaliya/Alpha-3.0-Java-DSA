import java.util.*;

public class pq16_3{
    public static int Profit(int price[]){
        int MaxProfit = 0;
        int BuyPrice = Integer.MAX_VALUE;
        for(int i=0 ; i<price.length ; i++){
            if(BuyPrice < price[i]){ //profit
                int profit = price[i] - BuyPrice;
                MaxProfit = Math.max(MaxProfit , profit);
            }
            else{
                BuyPrice = price[i];
            }
        }
        return MaxProfit;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the size of Array : ");
        int n = s.nextInt();
        int price[] = new int[n];
        for(int i=0 ; i<n ; i++){
            price[i] = s.nextInt();
        }
        System.out.print("Maximum Profit is " + Profit(price));
    }
}