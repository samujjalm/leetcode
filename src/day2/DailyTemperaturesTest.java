package day2;

import testutil.Assert;

public class DailyTemperaturesTest {
    public static void main(String[] args) {
        basicCase();
        System.out.println("DailyTemperaturesTest: all assertions passed");
    }

    static void basicCase() {
        int[] temperatures = {73, 74, 75, 71, 69, 72, 76, 73};
        int[] expected = {1, 1, 4, 2, 1, 1, 0, 0};
        Assert.arrayEquals(expected, DailyTemperatures.dailyTemperatures(temperatures), "days until a warmer temperature");
    }
}
