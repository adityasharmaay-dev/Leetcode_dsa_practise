class Solution {
    public class pair{
        int first;
        int sec;
        pair(int first, int sec){
            this.first = first;
            this.sec = sec;
        }
    }
    public class tuple{
        int first;
        int sec;
        int third;
        tuple(int first, int sec, int third){
            this.first = first;
            this.sec = sec;
            this.third = third;
        }
    }
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<ArrayList<pair>> adj = new ArrayList<>();
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }
        int m = flights.length;
        for(int i=0; i<m; i++){
            int u = flights[i][0];
            int v = flights[i][1];
            int w = flights[i][2];
            adj.get(u).add(new pair(v,w));
        }

        Queue<tuple> q = new LinkedList<>();  // stops src dist
        q.add(new tuple(0,src, 0));
        int dist[] = new int[n];
        Arrays.fill(dist, (int)(1e9));
        dist[src] = 0;

        while(!q.isEmpty()){
            tuple it = q.poll();
            int stops = it.first;
            int node = it.sec;
            int cost = it.third;
            if(stops>k) continue;
            for(pair iter: adj.get(node)){
                int adjnode = iter.first;
                int reach = iter.sec;
                if(cost+reach < dist[adjnode] && stops<=k){
                    dist[adjnode] = cost + reach;
                    q.add(new tuple(stops + 1, adjnode, dist[adjnode]));
                }
            }
        }
        if(dist[dst] == (int)(1e9)) return -1;
        return dist[dst];
    }
}