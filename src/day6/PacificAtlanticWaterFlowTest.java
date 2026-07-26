package day6;

import java.util.Arrays;
import java.util.List;

import testutil.Assert;

public class PacificAtlanticWaterFlowTest {
    public static void main(String[] args) {
        basicCase();
        singleCellReachesBoth();
        System.out.println("PacificAtlanticWaterFlowTest: all assertions passed");
    }

    static void basicCase() {
        int[][] heights = {
                {1, 2, 2, 3, 5},
                {3, 2, 3, 4, 4},
                {2, 4, 5, 3, 1},
                {6, 7, 1, 4, 5},
                {5, 1, 1, 2, 4}
        };
        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(0, 4), Arrays.asList(1, 3), Arrays.asList(1, 4),
                Arrays.asList(2, 2), Arrays.asList(3, 0), Arrays.asList(3, 1),
                Arrays.asList(4, 0)
        );
        Assert.equals(expected, PacificAtlanticWaterFlow.pacificAtlantic(heights),
                "cells draining to both oceans");
    }

    static void singleCellReachesBoth() {
        // A 1x1 grid touches every border, so it trivially reaches both oceans.
        Assert.equals(Arrays.asList(Arrays.asList(0, 0)),
                PacificAtlanticWaterFlow.pacificAtlantic(new int[][]{{1}}), "single cell touches both oceans");
    }
}
