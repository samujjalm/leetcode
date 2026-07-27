package day7;

import testutil.Assert;

public class ClimbingStairsTest {
    public static void main(String[] args) {
        basicCases();
        System.out.println("ClimbingStairsTest: all assertions passed");
    }

    static void basicCases() {
        Assert.equals(1, ClimbingStairs.climbStairs(1), "one step, one way");
        Assert.equals(2, ClimbingStairs.climbStairs(2), "1+1 or 2");
        Assert.equals(3, ClimbingStairs.climbStairs(3), "Fibonacci continues");
        Assert.equals(8, ClimbingStairs.climbStairs(5), "5 steps yields 8 ways");
    }
}
