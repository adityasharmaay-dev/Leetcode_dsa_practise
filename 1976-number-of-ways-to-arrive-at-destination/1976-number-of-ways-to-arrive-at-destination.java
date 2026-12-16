class Solution {
    class Pair{
        int first;
        long sec;

        Pair(int first, long sec){
            this.first = first;
            this.sec = sec;
        }
    }

    public int countPaths(int n, int[][] roads) {
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();

        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0; i<roads.length; i++){
            int u = roads[i][0];
            int v = roads[i][1];
            int w = roads[i][2];

            adj.get(u).add(new Pair(v,w));
            adj.get(v).add(new Pair(u,w));
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>((x,y)->Long.compare(x.sec,y.sec));

        long dist[] = new long[n];
        long ways[] = new long[n];

        Arrays.fill(dist,Long.MAX_VALUE);

        int mod = 1000000007;

        dist[0] = 0;
        ways[0] = 1;

        pq.add(new Pair(0,0));

        while(!pq.isEmpty()){
            Pair it = pq.poll();

            int node = it.first;
            long d = it.sec;

            if(d > dist[node]) continue;

            for(Pair adjNode : adj.get(node)){
                int v = adjNode.first;
                long wt = adjNode.sec;

                long newDist = d + wt;

                if(newDist < dist[v]){
                    dist[v] = newDist;
                    ways[v] = ways[node];
                    pq.add(new Pair(v,newDist));
                }
                else if(newDist == dist[v]){
                    ways[v] = (ways[v] + ways[node]) % mod;
                }
            }
        }

        return (int)(ways[n-1] % mod);
    }
}