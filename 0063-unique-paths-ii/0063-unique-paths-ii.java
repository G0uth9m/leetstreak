class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int[][] dp=new int[obstacleGrid.length][obstacleGrid[0].length];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        int tot=run(0,0,obstacleGrid,dp);

        return tot;
    }
    static int run(int i, int j, int[][] grid,int[][] dp){
        if(i>grid.length-1 || j>grid[0].length-1 || grid[i][j]==1){
            return 0;
        }
        if(i==grid.length-1 && j==grid[0].length-1){
            return 1;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int right=run(i,j+1,grid,dp);
        int down=run(i+1,j,grid,dp);
        return dp[i][j]=right+down;
    }
}