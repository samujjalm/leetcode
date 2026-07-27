package day8;

public class BestTimeBuySellCooldown {
    public static int maxProfit(int[] prices) {
        // Three mutually exclusive states at the end of each day:
        //   holding   - own a share
        //   sold      - sold TODAY, so tomorrow is a forced cooldown
        //   resting   - own nothing and are free to buy tomorrow
        int holding = Integer.MIN_VALUE;
        int sold = 0;
        int resting = 0;

        for (int price : prices) {
            int prevHolding = holding;
            int prevSold = sold;
            int prevResting = resting;

            // Either keep holding, or buy today — buying is only legal from `resting`,
            // which is precisely what enforces the cooldown.
            holding = Math.max(prevHolding, prevResting - price);
            sold = prevHolding + price;
            // Resting means yesterday you either rested or completed a cooldown.
            resting = Math.max(prevResting, prevSold);
        }
        // Never end still holding a share — that profit is unrealised.
        return Math.max(sold, resting);
    }
}
