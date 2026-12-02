class Solution {
    public int cherryPickup(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][][] dp = new int[m][n][n];

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                for(int k=0; k<n; k++){
                    dp[i][j][k] = -1;
                }
            }
        }

        return helper(grid, dp, 0, 0, n-1);
    }

    public int helper(int[][] grid, int[][][] dp, int i, int j1, int j2){
        int m = grid.length;
        int n = grid[0].length;

        if(j1<0 || j1>=n || j2<0 || j2>=n){
            return -1000000000;
        }

        if(i == m-1){
            if(j1 == j2){
                return grid[i][j1];
            }
            return grid[i][j1] + grid[i][j2];
        }

        if(dp[i][j1][j2] != -1){
            return dp[i][j1][j2];
        }

        int ans = -1000000000;

        for(int a=-1; a<=1; a++){
            for(int b=-1; b<=1; b++){
                int value = 0;

                if(j1 == j2){
                    value = grid[i][j1];
                }
                else{
                    value = grid[i][j1] + grid[i][j2];
                }

                value += helper(grid, dp, i+1, j1+a, j2+b);

                ans = Math.max(ans, value);
            }
        }

        dp[i][j1][j2] = ans;
        return dp[i][j1][j2];
    }
}