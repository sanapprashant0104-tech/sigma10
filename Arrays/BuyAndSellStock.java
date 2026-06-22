//    Question :-
//        You are given an array prices where prices[i] is the price of a given stock on the ith day.
//        You want to maximize your profit by choosing a single day to buy one stock and choosing a different
//        day in the future to sell that stock. Return the maximum profit you can achieve from this transaction.
//        If you cannot achieve any profit, return 0.
//
//    Solution :-
//        Keep track of the minimum stock price seen so far. Whenever a higher price is found, calculate the profit by
//        selling at that price and update the maximum profit. If a lower price is found, treat it as the new buying price.

//  code

package Arrays;

public class BuyAndSellStock {
    public static void main(String[] args) {
        int[] prices = {7,1,5,3,6,4};

        System.out.println(stockProfit(prices));
    }

    // written by me
    private static int stockProfit(int[] prices) {
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int i = 0; i < prices.length; i++) {
            if (buyPrice < prices[i]) {
                int profit = prices[i] - buyPrice;
                maxProfit = Math.max(maxProfit, profit);
            } else {
                buyPrice = prices[i];
            }
        }
        return maxProfit;
    }


    // chatGPT
    public static int maxProfit(int[] prices) {

        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int i = 0; i < prices.length; i++) {

            minPrice = Math.min(minPrice, prices[i]);

            int profit = prices[i] - minPrice;

            maxProfit = Math.max(maxProfit, profit);
        }

        return maxProfit;
    }
}
