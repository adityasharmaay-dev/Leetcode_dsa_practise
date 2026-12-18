
class DSU {
    int parent[];
    int size[];

    DSU(int n) {
        parent = new int[n+1];
        size = new int[n+1];

        for(int i=0; i<=n; i++){
            parent[i] = i;
            size[i] = 1;
        }
    }

    int find(int node) {
        if(parent[node] == node) return node;

        return parent[node] = find(parent[node]);
    }

    void union(int u, int v) {
        int pu = find(u);
        int pv = find(v);

        if(pu == pv) return;

        if(size[pu] < size[pv]){
            parent[pu] = pv;
            size[pv] += size[pu];
        }
        else{
            parent[pv] = pu;
            size[pu] += size[pv];
        }
    }
}

class Solution {
    public int findCircleNum(int[][] isConnected) {
        int V = isConnected.length;
        DSU ds = new DSU(V);
        for(int i=0; i<V; i++){
            for(int j=0; j<V; j++){
                if(isConnected[i][j] == 1){
                    ds.union(i,j);
                }
            }
        }
        int count = 0;
        for(int i=0; i<V; i++){
            if(ds.find(i)==i){
                count++;
            }
        }
        return count;
    }
}