class Solution {
    public int findCenter(int[][] edge) {
        int lastSeen1 = edge[0][0];
        int lastSeen2 = edge[0][1];

        int nextSeen1 = edge[1][0];
        int nextSeen2 = edge[1][1];

        if(lastSeen1 == nextSeen1 || lastSeen1 == nextSeen2){
            return lastSeen1;
        }
        return lastSeen2;
    }
}