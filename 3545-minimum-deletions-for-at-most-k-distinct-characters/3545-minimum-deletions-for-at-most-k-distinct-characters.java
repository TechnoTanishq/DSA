class Pair{
    char ch;
    int freq;

    public Pair(char c , int f){
        this.ch = c ;
        this.freq = f;
    }
}

class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        HashMap<Character,Integer> map = new HashMap<>();

        for(int i = 0 ; i < n ; i++){
            map.put(s.charAt(i) , map.getOrDefault(s.charAt(i),0)+1);
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)-> a.freq-b.freq);

        int mapSize = map.size();

        for(Map.Entry<Character , Integer> entry : map.entrySet()){
            char ch = entry.getKey();
            int freq = entry.getValue();

            Pair pair = new Pair(ch , freq);
            pq.offer(pair);
        }

        int delLen = mapSize - k;
        int ans = 0 ;


        for(int i = 0 ; i < delLen ; i++){
            Pair cur = pq.poll();
            int freq = cur.freq;
            ans+=freq;
        }


        return ans ;



    }
}