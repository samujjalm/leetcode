package day5;

import java.util.Arrays;
import java.util.List;

import testutil.Assert;

public class WordSearchIITest {
    public static void main(String[] args) {
        basicCase();
        noWordsFound();
        System.out.println("WordSearchIITest: all assertions passed");
    }

    static void basicCase() {
        char[][] board = {
                {'o', 'a', 'a', 'n'},
                {'e', 't', 'a', 'e'},
                {'i', 'h', 'k', 'r'},
                {'i', 'f', 'l', 'v'}
        };
        String[] words = {"oath", "pea", "eat", "rain"};
        List<String> found = WordSearchII.findWords(board, words);
        Assert.equals(Arrays.asList("oath", "eat"), found, "only oath and eat are present on the board");
    }

    static void noWordsFound() {
        char[][] board = {{'a', 'b'}, {'c', 'd'}};
        List<String> found = WordSearchII.findWords(board, new String[]{"xyz"});
        Assert.isTrue(found.isEmpty(), "no matches yields an empty list");
    }
}
