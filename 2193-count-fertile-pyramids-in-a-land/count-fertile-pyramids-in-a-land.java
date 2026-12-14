class Solution {
    public int countPyramids(int[][] grid) {
          int m=grid.length;
          int n=grid[0].length;

          int[][] dp=new int[m][n];
          int ans=0;
         //upright pyramid
          for(int i=m-1;i>=0;i--){
            for(int j=0;j<n;j++){
                if(grid[i][j]==0){
                    continue;
                }

                if(i==m-1 || j==0 || j==n-1){
                    dp[i][j]=1;
                    continue;
                }

                dp[i][j]=Math.min(Math.min(dp[i+1][j-1],dp[i+1][j+1]),dp[i+1][j])+1;
                ans+=dp[i][j]-1;
            }

          }
//inverse
          for(int i=0;i<m;i++){
             for(int j=0;j<n;j++){
                if(grid[i][j]==0) continue;

                if(i==0 || j==0 || j==n-1){
                    dp[i][j]=1;
                    continue;
                }

                dp[i][j]=Math.min(Math.min(dp[i-1][j-1],dp[i-1][j+1]),dp[i-1][j])+1;
                ans+=dp[i][j]-1;
             }
          }
          return ans;
    }
}