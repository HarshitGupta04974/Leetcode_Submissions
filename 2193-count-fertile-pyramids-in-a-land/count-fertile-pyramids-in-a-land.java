class Solution {
    private static int help(int grid[][],int i,int j,int dp[][])
    {   
        int n=grid.length;
        int m=grid[0].length;
        if(i>=n||j<0||j>=m)
        {
            return 0;
        }
        if(grid[i][j]==0)
        {
            return 0;
        }
        if(dp[i][j]!=-1)
        {
            return dp[i][j];
        }
        if(i==n-1)
        {
            return dp[i][j]=1;
        }
        int left=help(grid,i+1,j-1,dp);
        int down=help(grid,i+1,j,dp);
        int right=help(grid,i+1,j+1,dp);
        return dp[i][j]=1+Math.min(left,Math.min(down,right));
    }
    private static int count(int[][]grid)
    {   int n=grid.length;
        int m=grid[0].length;
        int dp[][]=new int[n][m];
        for(int rows[]:dp) Arrays.fill(rows,-1);
        int ans=0;
        for(int i=0;i<grid.length;i++)
        {
            for(int j=0;j<grid[0].length;j++)
            {   
                if(grid[i][j]==1)
                ans+=help(grid,i,j,dp)-1;
            }
        }
        return ans;
    }
    public int countPyramids(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int normal=count(grid);
        int rev[][]=new int[n][m];
        for(int i=0;i<n;i++)
            rev[i]=grid[n-1-i].clone();
        int inv=count(rev);
        return normal+inv;
    }
}