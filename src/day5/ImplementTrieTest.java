package day5;

import testutil.Assert;

public class ImplementTrieTest {
    public static void main(String[] args) {
        basicSequence();
        prefixIsNotAWord();
        System.out.println("ImplementTrieTest: all assertions passed");
    }

    static void basicSequence() {
        ImplementTrie trie = new ImplementTrie();
        trie.insert("apple");
        Assert.isTrue(trie.search("apple"), "inserted word is found");
        Assert.isFalse(trie.search("app"), "\"app\" was never inserted as a word");
        Assert.isTrue(trie.startsWith("app"), "\"app\" is a prefix of \"apple\"");
        trie.insert("app");
        Assert.isTrue(trie.search("app"), "\"app\" is a word once inserted");
    }

    static void prefixIsNotAWord() {
        ImplementTrie trie = new ImplementTrie();
        trie.insert("hello");
        Assert.isFalse(trie.search("hell"), "a prefix is not automatically a word");
        Assert.isFalse(trie.startsWith("world"), "unrelated prefix is absent");
    }
}
