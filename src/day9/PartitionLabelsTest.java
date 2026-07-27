package day9;

import java.util.Arrays;

import testutil.Assert;

public class PartitionLabelsTest {
    public static void main(String[] args) {
        threeParts();
        singlePartWhenLettersRecur();
        System.out.println("PartitionLabelsTest: all assertions passed");
    }

    static void threeParts() {
        Assert.equals(Arrays.asList(9, 7, 8),
                PartitionLabels.partitionLabels("ababcbacadefegdehijhklij"), "three maximal partitions");
    }

    static void singlePartWhenLettersRecur() {
        // 'e' reappears at the very end, so the whole string is forced into one part.
        Assert.equals(Arrays.asList(10), PartitionLabels.partitionLabels("eccbbbbdec"),
                "a late repeat forces one partition");
    }
}
