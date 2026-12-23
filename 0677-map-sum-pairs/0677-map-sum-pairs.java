class TrieNode{
    TrieNode[] children;
    int sum;

    public TrieNode(){
        children = new TrieNode[26];
        sum = 0;
    }
}

class MapSum {

    HashMap<String,Integer> map = new HashMap<>();
    TrieNode root;

    public MapSum() {
        root = new TrieNode();
    }
    
    public void insert(String key, int newVal) {
        TrieNode cur = root;
        int oldVal = map.getOrDefault(key , 0);
        int diff = newVal - oldVal;

        for(char ch : key.toCharArray()){
            int index = ch - 'a';
            if(cur.children[index] == null){
                cur.children[index] = new TrieNode();
            }
            cur = cur.children[index];
            cur.sum += diff;
        }
        map.put(key , newVal);
    }
    
    public int sum(String prefix) {
        TrieNode cur = root;
        for(char ch : prefix.toCharArray()){
            int index = ch - 'a';
            if(cur.children[index] == null){
                return 0;
            }
            cur = cur.children[index];
        }

        return cur.sum;
    }
}

/**
 * Your MapSum object will be instantiated and called as such:
 * MapSum obj = new MapSum();
 * obj.insert(key,val);
 * int param_2 = obj.sum(prefix);
 */