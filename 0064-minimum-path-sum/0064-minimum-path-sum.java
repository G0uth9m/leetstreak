class Solution {
    public int minPathSum(int[][] grid) {
        int[][] dp=new int[grid.length][grid[0].length];
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                dp[i][j]=-1;
            }
        }
        return run(0,0,grid,dp);
    }
    static int run(int i,int j,int[][] grid,int[][] dp){
        if(i==grid.length-1 && j==grid[0].length-1){
            return grid[i][j];
        } 
        if(i>grid.length-1 || j>grid[0].length-1){
            return Integer.MAX_VALUE;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int right=run(i,j+1,grid,dp);
        int down=run(i+1,j,grid,dp);
        return dp[i][j]=grid[i][j]+Math.min(right,down);
    }
}