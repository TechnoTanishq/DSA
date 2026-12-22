class TrieNode{
    TrieNode[] children;
    boolean isEnd;

     public TrieNode() {
        children = new TrieNode[26];
        isEnd = false;
    }
}

class Trie {
  TrieNode root;

    public Trie() {
       root = new TrieNode();
    }
    
    public void insert(String word) {
        TrieNode cur = root;

        for(char ch : word.toCharArray()){
            int index = ch - 'a';
            if(cur.children[index] == null){
               cur.children[index] = new TrieNode();
            }
            cur = cur.children[index];
        }
        cur.isEnd = true;
    }
    
    public boolean search(String word) {
        TrieNode cur = root;

        for(char ch : word.toCharArray()){
            int index = ch - 'a';
            if(cur.children[index] == null){
                return false;
            }
            cur = cur.children[index];
        }
        return cur.isEnd;
    }
    
    public boolean startsWith(String prefix) {
        TrieNode cur = root;

        for(char ch : prefix.toCharArray()){
            int index = ch - 'a';
            if(cur.children[index] == null){
                return false;
            }
            cur = cur.children[index];
        }
       return true;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */