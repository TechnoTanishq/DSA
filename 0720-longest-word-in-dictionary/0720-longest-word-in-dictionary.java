class Solution {
    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd = false;
    }

    public String longestWord(String[] words) {
        TrieNode root = new TrieNode();

        for (String word : words) {
            TrieNode cur = root;
            for (char ch : word.toCharArray()) {
                int index = ch - 'a';
                if (cur.children[index] == null) {
                    cur.children[index] = new TrieNode();
                }
                cur = cur.children[index];
            }
            cur.isEnd = true;
        }

        String ans = "";
        for (String word : words) {
            if (word.length() < ans.length() || (word.length() == ans.length() && word.compareTo(ans) >= 0)) {
                continue;
            }

            TrieNode cur = root;
            boolean valid = true;
            for (char ch : word.toCharArray()) {
                cur = cur.children[ch - 'a'];
                if (!cur.isEnd) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                ans = word;
            }
        }

        return ans;
    }
}