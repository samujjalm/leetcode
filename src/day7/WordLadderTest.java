package day7;

import java.util.Arrays;

import testutil.Assert;

public class WordLadderTest {
    public static void main(String[] args) {
        classicLadder();
        endWordMissing();
        System.out.println("WordLadderTest: all assertions passed");
    }

    static void classicLadder() {
        // hit -> hot -> dot -> dog -> cog is 5 WORDS, not 4 transformations.
        Assert.equals(5, WordLadder.ladderLength("hit", "cog",
                Arrays.asList("hot", "dot", "dog", "lot", "log", "cog")), "shortest ladder counts words");
    }

    static void endWordMissing() {
        Assert.equals(0, WordLadder.ladderLength("hit", "cog",
                Arrays.asList("hot", "dot", "dog", "lot", "log")), "endWord absent from the dictionary");
    }
}
