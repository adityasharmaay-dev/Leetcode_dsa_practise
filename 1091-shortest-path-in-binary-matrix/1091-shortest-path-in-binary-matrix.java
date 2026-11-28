class Solution {
    class Pair{
        int first;
        int sec;
        int dist;
        Pair(int first, int sec, int dist){
            this.first = first;
            this.sec = sec;
            this.dist = dist;
        }
    }

    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if(grid[0][0] == 1 || grid[n-1][n-1] == 1) return -1;

        PriorityQueue<Pair> pq = new PriorityQueue<>((x,y) -> Integer.compare(x.dist,y.dist));
        int dist[][] = new int[n][n];

        for(int i=0; i<n; i++){
            Arrays.fill(dist[i],(int)1e9);
        }

        dist[0][0] = 1;
        pq.add(new Pair(0,0,1));

        int dr[] = {-1,-1,-1,0,0,1,1,1};
        int dc[] = {-1,0,1,-1,1,-1,0,1};

        while(!pq.isEmpty()){
            Pair it = pq.poll();
            int r = it.first;
            int c = it.sec;
            int d = it.dist;

            if(d > dist[r][c]) continue;

            if(r == n-1 && c == n-1) return d;

            for(int i=0; i<8; i++){
                int nr = r + dr[i];
                int nc = c + dc[i];

                if(nr>=0 && nr<n && nc>=0 && nc<n && grid[nr][nc] == 0){
                    if(d+1 < dist[nr][nc]){
                        dist[nr][nc] = d+1;
                        pq.add(new Pair(nr,nc,dist[nr][nc]));
                    }
                }
            }
        }

        return -1;
    }
}