
class Solution {
    class Pair{
        int first;
        int sec;
        int effort;
        Pair(int first, int sec, int effort){
            this.first = first;
            this.sec = sec;
            this.effort = effort;
        }
    }

    public int minimumEffortPath(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;

        PriorityQueue<Pair> pq = new PriorityQueue<>((x,y) -> Integer.compare(x.effort,y.effort));
        int dist[][] = new int[n][m];

        for(int i=0; i<n; i++){
            Arrays.fill(dist[i],(int)1e9);
        }

        dist[0][0] = 0;
        pq.add(new Pair(0,0,0));

        int dr[] = {-1,0,1,0};
        int dc[] = {0,1,0,-1};

        while(!pq.isEmpty()){
            Pair it = pq.poll();
            int r = it.first;
            int c = it.sec;
            int effort = it.effort;

            if(effort > dist[r][c]) continue;

            if(r == n-1 && c == m-1) return effort;

            for(int i=0; i<4; i++){
                int nr = r + dr[i];
                int nc = c + dc[i];

                if(nr>=0 && nr<n && nc>=0 && nc<m){
                    int diff = Math.abs(heights[r][c] - heights[nr][nc]);
                    int newEffort = Math.max(effort,diff);

                    if(newEffort < dist[nr][nc]){
                        dist[nr][nc] = newEffort;
                        pq.add(new Pair(nr,nc,newEffort));
                    }
                }
            }
        }

        return 0;
    }
}
