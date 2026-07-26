package day1;

import testutil.Assert;

public class BestTimeToBuySellStockTest {
    public static void main(String[] args) {
        profitablePrices();
        decreasingPricesYieldNoProfit();
        System.out.println("BestTimeToBuySellStockTest: all assertions passed");
    }

    static void profitablePrices() {
        int[] prices = {7, 1, 5, 3, 6, 4};
        Assert.equals(5, BestTimeToBuySellStock.maxProfit(prices), "buy at 1, sell at 6");
    }

    static void decreasingPricesYieldNoProfit() {
        int[] prices = {7, 6, 4, 3, 1};
        Assert.equals(0, BestTimeToBuySellStock.maxProfit(prices), "no profitable transaction possible");
    }
}
