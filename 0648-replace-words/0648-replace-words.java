
class TrieNode {
    TrieNode[] children;
    boolean isEnd;

    public TrieNode() {
        children = new TrieNode[26];
        isEnd = false;
    }
}

class Solution {

    TrieNode root;

    public Solution() {
        root = new TrieNode();
    }

    // Insert all dictionary roots into Trie
    public void insert(List<String> dict) {

        for (String str : dict) {
            TrieNode current = root;

            for (char ch : str.toCharArray()) {
                int index = ch - 'a';

                if (current.children[index] == null) {
                    current.children[index] = new TrieNode();
                }

                current = current.children[index];
            }

            current.isEnd = true;
        }
    }

    // Find the shortest matching root
    public String find(String str) {

        TrieNode cur = root;
        StringBuilder sb = new StringBuilder();

        for (char ch : str.toCharArray()) {
            int index = ch - 'a';

            if (cur.children[index] == null) {
                return null;
            }

            cur = cur.children[index];
            sb.append(ch);

            // First ending node gives the shortest root
            if (cur.isEnd) {
                return sb.toString();
            }
        }

        return null;
    }

    public String replaceWords(List<String> dictionary, String sentence) {

        insert(dictionary);

        String[] strArr = sentence.split(" ");

        for (int i = 0; i < strArr.length; i++) {

            String replacement = find(strArr[i]);

            if (replacement != null) {
                strArr[i] = replacement;
            }
        }

        return String.join(" ", strArr);
    }
}
