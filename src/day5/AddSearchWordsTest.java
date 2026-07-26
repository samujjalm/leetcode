package day5;

import testutil.Assert;

public class AddSearchWordsTest {
    public static void main(String[] args) {
        basicSequence();
        wildcardMustStillMatchLength();
        System.out.println("AddSearchWordsTest: all assertions passed");
    }

    static void basicSequence() {
        AddSearchWords dict = new AddSearchWords();
        dict.addWord("bad");
        dict.addWord("dad");
        dict.addWord("mad");
        Assert.isFalse(dict.search("pad"), "\"pad\" was never added");
        Assert.isTrue(dict.search("bad"), "exact match");
        Assert.isTrue(dict.search(".ad"), "leading wildcard matches bad/dad/mad");
        Assert.isTrue(dict.search("b.."), "trailing wildcards match \"bad\"");
    }

    static void wildcardMustStillMatchLength() {
        AddSearchWords dict = new AddSearchWords();
        dict.addWord("bad");
        // A '.' matches exactly one character, never zero or many.
        Assert.isFalse(dict.search("...."), "four wildcards cannot match a 3-letter word");
        Assert.isFalse(dict.search(".."), "two wildcards cannot match a 3-letter word");
        Assert.isTrue(dict.search("..."), "three wildcards match a 3-letter word");
    }
}
