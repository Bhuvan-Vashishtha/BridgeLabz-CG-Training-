import java.util.*;
public class Problem7_buyAndSellStock {
    public static void main(String[] args) {
        int[] prices = {70, 15, 50, 30, 65, 40};
        int buy = prices[0];
        int sell = prices[0];
        int maxProfit = 0;
        
        for(int i=1; i<prices.length;i++){
            int currPrice = prices[i]-buy;
            if(currPrice > maxProfit){
                sell = prices[i];
            }
            if(prices[i] < buy){
                buy = prices[i];
            }
            maxProfit = Math.max(maxProfit, currPrice);
        }
        System.out.print("Rs " + maxProfit +" Buy @ Rs " + buy + ", Sell @ Rs " + sell);
    }
}