package day9;

import testutil.Assert;

public class RegularExpressionMatchingTest {
    public static void main(String[] args) {
        literalMismatch();
        starRepeats();
        dotStarMatchesAnything();
        starCanMatchZero();
        emptyStringWithStar();
        System.out.println("RegularExpressionMatchingTest: all assertions passed");
    }

    static void literalMismatch() {
        Assert.isFalse(RegularExpressionMatching.isMatch("aa", "a"), "pattern is too short");
    }

    static void starRepeats() {
        Assert.isTrue(RegularExpressionMatching.isMatch("aa", "a*"), "a* covers both a's");
    }

    static void dotStarMatchesAnything() {
        Assert.isTrue(RegularExpressionMatching.isMatch("ab", ".*"), ".* matches any sequence");
    }

    static void starCanMatchZero() {
        // c* contributes nothing here — that zero-occurrence branch is essential.
        Assert.isTrue(RegularExpressionMatching.isMatch("aab", "c*a*b"), "c* matches zero c's");
        Assert.isFalse(RegularExpressionMatching.isMatch("mississippi", "mis*is*p*."), "pattern cannot cover the tail");
    }

    static void emptyStringWithStar() {
        Assert.isTrue(RegularExpressionMatching.isMatch("", "a*"), "a* matches the empty string");
    }
}
