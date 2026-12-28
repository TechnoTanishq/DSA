class DSU{
    int[] parent ;
    int[] rank;

    public DSU(int n ){
        parent = new int[n];
        rank = new int[n];

        for(int i = 0 ; i < n ; i++){
            parent[i] = i;
        }
    }

    public int find(int x ){
        if(parent[x] != x){
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public boolean union(int x , int y){
        int px = find(x);
        int py = find(y);

        if(px == py)return false;


        if(rank[px] > rank[py]){
            parent[py] = px;
        }
        else if(rank[py] > rank[px]){
            parent[px] = py;
        }
        else{
            parent[py] = px;
            rank[px]++;
        }
        return true;
    }
}
class Solution {
    public int makeConnected(int n, int[][] connections) {
        int m = connections.length;
        DSU dsu = new DSU(n);

        if(m < n-1)return -1;
        int extra = 0 ;

        for(int[] con : connections){
            int u = con[0];
            int v = con[1];

            if(dsu.find(u) == dsu.find(v)){
                //already connected - dont make union again 
                extra++;
            }
            else{
                dsu.union(u,v);
            }
        }


        //counting the number of components 
        int components = 0;
        for(int i = 0 ; i < n ; i++){
            if(dsu.parent[i] == i){
                components++;
            }
        }

        if(extra >= (components-1)){
            return components-1;
        }

        return -1 ;

    }
}