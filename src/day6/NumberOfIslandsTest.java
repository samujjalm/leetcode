package day6;

import testutil.Assert;

public class NumberOfIslandsTest {
    public static void main(String[] args) {
        threeIslands();
        allWater();
        diagonalsDoNotConnect();
        System.out.println("NumberOfIslandsTest: all assertions passed");
    }

    static void threeIslands() {
        char[][] grid = {
                {'1', '1', '0', '0', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '1', '0', '0'},
                {'0', '0', '0', '1', '1'}
        };
        Assert.equals(3, NumberOfIslands.numIslands(grid), "one 4-cell island plus two smaller ones");
    }

    static void allWater() {
        char[][] grid = {{'0', '0'}, {'0', '0'}};
        Assert.equals(0, NumberOfIslands.numIslands(grid), "no land at all");
    }

    static void diagonalsDoNotConnect() {
        // Only the 4 cardinal directions are explored, so a diagonal touch is 2 islands.
        char[][] grid = {{'1', '0'}, {'0', '1'}};
        Assert.equals(2, NumberOfIslands.numIslands(grid), "diagonal neighbours are separate islands");
    }
}
