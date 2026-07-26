package day5;

import testutil.Assert;

public class LastStoneWeightTest {
    public static void main(String[] args) {
        basicCase();
        singleStone();
        allStonesCancel();
        System.out.println("LastStoneWeightTest: all assertions passed");
    }

    static void basicCase() {
        Assert.equals(1, LastStoneWeight.lastStoneWeight(new int[]{2, 7, 4, 1, 8, 1}), "classic example leaves a stone of weight 1");
    }

    static void singleStone() {
        Assert.equals(3, LastStoneWeight.lastStoneWeight(new int[]{3}), "nothing to smash — the stone survives as-is");
    }

    static void allStonesCancel() {
        // Equal stones destroy each other, so the heap can empty entirely.
        Assert.equals(0, LastStoneWeight.lastStoneWeight(new int[]{5, 5}), "identical stones annihilate, leaving 0");
    }
}
