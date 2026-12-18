class Solution {

    public int findUPar(int node, int parent[]) {
        if(node == parent[node]) return node;

        return parent[node] = findUPar(parent[node], parent);
    }

    public void unionBySize(int u, int v, int parent[], int size[]) {
        int ulp_u = findUPar(u, parent);
        int ulp_v = findUPar(v, parent);

        if(ulp_u == ulp_v) return;

        if(size[ulp_u] < size[ulp_v]) {
            parent[ulp_u] = ulp_v;
            size[ulp_v] += size[ulp_u];
        }
        else {
            parent[ulp_v] = ulp_u;
            size[ulp_u] += size[ulp_v];
        }
    }

    public int makeConnected(int n, int[][] edges) {
        int ne = edges.length;

        if(ne < n-1) return -1;

        int parent[] = new int[n];
        int size[] = new int[n];

        for(int i=0; i<n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        for(int i=0; i<ne; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            unionBySize(u, v, parent, size);
        }

        int nc = 0;

        for(int i=0; i<n; i++) {
            if(parent[i] == i) nc++;
        }

        return nc-1;
    }
}