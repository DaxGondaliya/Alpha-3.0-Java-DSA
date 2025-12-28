public class BuyAndSellStocks{
    public static int stocks(int prices[]){
        int BuyPrice = Integer.MAX_VALUE ; //when buy price minimum profit maximum
        int MaxProfit = 0;

        for(int i=0 ; i<prices.length ; i++){ // time complexitiy O(n)
            if(BuyPrice < prices[i]){      //profit
                int profit = prices[i] - BuyPrice;
                MaxProfit = Math.max(MaxProfit , profit);
            }
            else{                         //when buy price more than selling than buy more stocks
                BuyPrice = prices[i];
            }
        }
        return MaxProfit;
    }

    public static void main(String arg[]){
        int prices[] = {7 , 1 , 5 , 3 , 6 , 4};
        System.out.print("Maximun Profit = " + stocks(prices));
    }
}