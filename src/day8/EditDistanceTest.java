package day8;

import testutil.Assert;

public class EditDistanceTest {
    public static void main(String[] args) {
        basicCases();
        emptySource();
        System.out.println("EditDistanceTest: all assertions passed");
    }

    static void basicCases() {
        Assert.equals(3, EditDistance.minDistance("horse", "ros"), "replace, delete, delete");
        Assert.equals(5, EditDistance.minDistance("intention", "execution"), "five edits");
    }

    static void emptySource() {
        // Nothing to transform, so every character must be inserted.
        Assert.equals(3, EditDistance.minDistance("", "abc"), "three insertions");
    }
}
