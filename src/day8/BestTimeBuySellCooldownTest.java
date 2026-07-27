package day8;

import testutil.Assert;

public class BestTimeBuySellCooldownTest {
    public static void main(String[] args) {
        cooldownLimitsProfit();
        singleDay();
        System.out.println("BestTimeBuySellCooldownTest: all assertions passed");
    }

    static void cooldownLimitsProfit() {
        // buy 1, sell 2, cooldown, buy 0, sell 2 = profit 3. Without the cooldown
        // rule a greedier schedule would earn more, so this proves the rule bites.
        Assert.equals(3, BestTimeBuySellCooldown.maxProfit(new int[]{1, 2, 3, 0, 2}), "two trades around a cooldown");
    }

    static void singleDay() {
        // Ending while still holding is never counted, so the answer is 0 not negative.
        Assert.equals(0, BestTimeBuySellCooldown.maxProfit(new int[]{1}), "no chance to sell");
    }
}
