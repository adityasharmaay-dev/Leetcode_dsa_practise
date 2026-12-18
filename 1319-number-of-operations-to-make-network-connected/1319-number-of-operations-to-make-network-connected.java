class Solution {
    public int makeConnected(int n, int[][] edges) {
        int ne = edges.length;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0; i<ne; i++){
            int u = edges[i][0];
            int v = edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean vis[] = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        int nc = 0;

        for(int i=0; i<n; i++){
            if(!vis[i]){
                q.add(i);
                vis[i] = true;
                nc++;

                while(!q.isEmpty()) {
                    int node = q.poll();

                    for(int it : adj.get(node)) {
                        if(!vis[it]) {
                            vis[it] = true;
                            q.add(it);
                        }
                    }
                }
            }
        }

        if(ne < n-1) return -1;

        return nc-1;
    }
}