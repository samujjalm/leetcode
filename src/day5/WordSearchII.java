package day5;

import java.util.ArrayList;
import java.util.List;

public class WordSearchII {
    private static class TrieNode {
        final TrieNode[] children = new TrieNode[26];
        // Holds the full word at its terminal node, so a hit needs no extra bookkeeping.
        String word;
    }

    public static List<String> findWords(char[][] board, String[] words) {
        TrieNode root = new TrieNode();
        for (String word : words) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                int i = c - 'a';
                if (node.children[i] == null) {
                    node.children[i] = new TrieNode();
                }
                node = node.children[i];
            }
            node.word = word;
        }

        List<String> result = new ArrayList<>();
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                dfs(board, r, c, root, result);
            }
        }
        return result;
    }

    private static void dfs(char[][] board, int r, int c, TrieNode node, List<String> result) {
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length) {
            return;
        }
        char ch = board[r][c];
        // '#' marks a cell already on the current path, preventing reuse.
        if (ch == '#') {
            return;
        }
        TrieNode next = node.children[ch - 'a'];
        // The trie prunes the search: no child means no word starts with this
        // prefix, so this whole branch is abandoned immediately.
        if (next == null) {
            return;
        }
        if (next.word != null) {
            result.add(next.word);
            // Clear it so the same word is never reported twice.
            next.word = null;
        }

        board[r][c] = '#';
        dfs(board, r + 1, c, next, result);
        dfs(board, r - 1, c, next, result);
        dfs(board, r, c + 1, next, result);
        dfs(board, r, c - 1, next, result);
        board[r][c] = ch;
    }
}
